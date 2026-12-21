package com.mj.employee.example.repository;

import com.mj.employee.example.model.entity.EmployeeEntity;
import com.mj.microservice.core.exception.TechnicalException;
import com.mj.microservice.core.model.QueryParam;
import com.mj.microservice.core.utils.ConverterUtils;
import com.mj.microservice.core.utils.MongoUtil;
import com.mongodb.client.result.DeleteResult;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.MongoOperations;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Repository;

@Repository
final class EmployeeMongoRepository implements EmployeeRepository {

    private Logger log = LoggerFactory.getLogger(getClass());

    private final MongoOperations mongoOperations;

    @Autowired
    public EmployeeMongoRepository(MongoOperations mongoOperations) {
        this.mongoOperations = mongoOperations;
    }

    @Override
    public Page<EmployeeEntity> findAll(QueryParam param, PageRequest pageRequest) {
        List<EmployeeEntity> employees = new LinkedList<>();

        var query = prepareQuery(param, true);
        var pageable = Pageable.unpaged();

        long totalElements = mongoOperations.count(query, EmployeeEntity.class);

        if (Objects.nonNull(pageRequest)) {
            int pageNumber = pageRequest.getPageNumber();
            int pageElements = pageRequest.getPageSize();

            var sort = Sort.by(Sort.Order.desc("creationDate"));

            query.with(sort);
            query.skip(pageNumber * pageElements);
            query.limit(pageElements);

            pageable = PageRequest.of(pageNumber, pageElements, sort);
        }

        try {
            log.info("Retrieving employees");
            employees = mongoOperations.find(query, EmployeeEntity.class);
        } catch (RuntimeException ex) {
            log.error("An unhandled exception has been thrown", ex);
        }

        return new PageImpl<>(employees, pageable, totalElements);
    }

    @Override
    public Optional<EmployeeEntity> find(QueryParam param) {
        var optional = Optional.<EmployeeEntity>empty();

        try {
            log.info("Retrieving employee");
            var query = MongoUtil.createQuery(param, true);
            if (MongoUtil.isNotEmptyQuery(query)) {
                var entity = mongoOperations.findOne(query, EmployeeEntity.class);
                if (Objects.nonNull(entity)) {
                    optional = Optional.of(ConverterUtils.convert(entity, EmployeeEntity.class));
                }
            }
        } catch (RuntimeException ex) {
            log.error("An unhandled exception has been thrown", ex);
        }

        return optional;
    }

    @Override
    public Optional<EmployeeEntity> findById(String employeeId) {
        var optional = Optional.<EmployeeEntity>empty();

        try {
            log.info("Retrieving employee by id");
            var query = new Query(Criteria.where("id").is(employeeId));
            var employee = mongoOperations.findOne(query, EmployeeEntity.class);
            optional = Optional.ofNullable(employee);
        } catch (RuntimeException ex) {
            log.error("An unhandled exception has been thrown", ex);
        }

        return optional;
    }

    @Override
    public Optional<EmployeeEntity> save(EmployeeEntity entity) {
        var optional = Optional.<EmployeeEntity>empty();

        try {
            log.info("Save new employee");
            if (Objects.nonNull(entity)) {
                optional = Optional.of(mongoOperations.save(entity));
            }
        } catch (RuntimeException ex) {
            log.error("An unhandled exception has been thrown", ex);
            throw new TechnicalException();
        }

        return optional;
    }

    @Override
    public boolean deleteAll(QueryParam param) {
        boolean isSucceeded = false;

        try {
            log.info("Delete employees");
            Query query = prepareQuery(param, true);
            DeleteResult result = mongoOperations.remove(query, EmployeeEntity.class);
            isSucceeded = result.getDeletedCount() > 0L;
        } catch (RuntimeException ex) {
            log.error("An unhandled exception has been thrown", ex);
            throw new TechnicalException();
        }

        return isSucceeded;
    }
}
