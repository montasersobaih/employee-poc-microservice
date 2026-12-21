package com.mj.employee.example.api.employee;

import com.mj.employee.example.model.Name;
import com.mj.employee.example.model.dto.command.AddEmployeeCommand;
import com.mj.employee.example.model.dto.command.DeleteEmployeeCommand;
import com.mj.employee.example.model.dto.command.GetEmployeeCommand;
import com.mj.employee.example.model.dto.command.GetEmployeesCommand;
import com.mj.employee.example.model.dto.command.UpdateEmployeeCommand;
import com.mj.employee.example.model.dto.response.AddEmployeeResponse;
import com.mj.employee.example.model.dto.response.GetEmployeeResponse;
import com.mj.employee.example.model.dto.response.GetEmployeesResponse;
import com.mj.employee.example.model.dto.response.UpdateEmployeeResponse;
import com.mj.microservice.core.command.CommandExecutor;
import com.mj.microservice.core.model.dto.GeneralDTO;
import com.mj.microservice.core.model.dto.HateoasDTO;
import com.mj.microservice.core.model.dto.MetadataDTO;
import com.mj.microservice.core.utils.HateoasUtils;
import com.mj.microservice.core.utils.ServletRequestUtils;
import java.time.LocalDate;
import java.util.Collection;
import javax.servlet.ServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

public class EmployeeRestImpl implements EmployeeRest {

    private final CommandExecutor executor;

    @Autowired
    public EmployeeRestImpl(CommandExecutor executor) {
        this.executor = executor;
    }

    @Override
    public GeneralDTO<GetEmployeesResponse> getEmployees(
            GetEmployeesCommand command,
            ServletRequest request) {
        var response = executor.execute(command);

        var requestParameters = ServletRequestUtils.getParameters(request);
        var metadata = new MetadataDTO(requestParameters, response.getPagination());
        // Object[] params = Stream.<Object>of(dateFrom, dateTo, offset, limit).filter(Objects::nonNull).toArray();
        Collection<HateoasDTO> links = HateoasUtils.preparingHateoas(getClass(), null);

        return new GeneralDTO<>(response, metadata, links);
    }

    @Override
    public GeneralDTO<GetEmployeeResponse> getEmployee(
            String id,
            ServletRequest request) {

        var response = executor.execute(new GetEmployeeCommand(id));
        var requestParameters = ServletRequestUtils.getParameters(request);
        var links = HateoasUtils.preparingHateoas(getClass(), id);

        return new GeneralDTO<>(response, new MetadataDTO(requestParameters));
    }

    @Override
    public ResponseEntity<GeneralDTO<AddEmployeeResponse>> addEmployee(
            AddEmployeeCommand command,
            ServletRequest request) {
        AddEmployeeResponse response = executor.execute(command);

        var metadata = ServletRequestUtils.getParameters(request);
        Collection<HateoasDTO> links = HateoasUtils.preparingHateoas(getClass(), response.getId());

        var dto = new GeneralDTO<>(response, new MetadataDTO(metadata), links);
        return ResponseEntity.status(HttpStatus.CREATED).contentType(MediaType.APPLICATION_JSON).body(dto);
    }

    @Override
    public ResponseEntity<GeneralDTO<UpdateEmployeeResponse>> updateEmployee(
            String id,
            UpdateEmployeeCommand command,
            ServletRequest request) {
        command.setId(id);

        var response = executor.execute(command);
        if (response.isNewRecord()) {
            var metadata = ServletRequestUtils.getParameters(request);
            var links = HateoasUtils.preparingHateoas(getClass(), id, command);

            var dto = new GeneralDTO<>(response, new MetadataDTO(metadata), links);
            return ResponseEntity.status(HttpStatus.OK).contentType(MediaType.APPLICATION_JSON).body(dto);
        }

        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @Override
    public ResponseEntity<Void> deleteEmployees(
            String id,
            Name name,
            String email,
            LocalDate birthDate,
            String speciality,
            String nationality,
            Double salary,
            LocalDate dateFrom,
            LocalDate dateTo,
            ServletRequest request
    ) {
        DeleteEmployeeCommand command = new DeleteEmployeeCommand(
                id, name, email, birthDate, speciality, nationality, salary/*, dateFrom, dateTo*/
        );

        boolean isDone = executor.execute(command);
        return new ResponseEntity<>(isDone ? HttpStatus.OK : HttpStatus.NO_CONTENT);
    }

    @Override
    public ResponseEntity<Void> deleteEmployee(
            String id,
            ServletRequest request) {
        DeleteEmployeeCommand command = new DeleteEmployeeCommand(null);

        boolean isDone = executor.execute(command);
        return new ResponseEntity<>(isDone ? HttpStatus.OK : HttpStatus.NO_CONTENT);
    }
}
