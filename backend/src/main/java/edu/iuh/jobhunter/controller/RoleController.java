package edu.iuh.jobhunter.controller;

import com.turkraft.springfilter.boot.Filter;

import edu.iuh.jobhunter.domain.Role;
import edu.iuh.jobhunter.domain.response.ResultPaginationDTO;
import edu.iuh.jobhunter.service.RoleService;
import edu.iuh.jobhunter.util.annotation.ApiMessage;
import edu.iuh.jobhunter.util.error.IdInvalidException;
import jakarta.validation.Valid;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequestMapping(path = "/api/v1")
@RestController
public class RoleController {
    private final RoleService roleService;

    public RoleController(RoleService roleService) {
        this.roleService = roleService;
    }

    @PostMapping("/roles")
    @ApiMessage("Create a role")
    public ResponseEntity<Role> create(@Valid @RequestBody Role role) throws IdInvalidException {
        if (this.roleService.existsByName(role.getName())) {
            throw new IdInvalidException("role voi name: " + role.getName() + " da ton tai");
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(this.roleService.create(role));
    }

    @PutMapping("/roles")
    @ApiMessage("Update a role")
    public ResponseEntity<Role> update(@Valid @RequestBody Role role) throws IdInvalidException {
        if (this.roleService.fetchById(role.getId()) == null) {
            throw new IdInvalidException("role voi id: " + role.getId() + " khong ton tai");
        }
//        if (this.roleService.existsByName(role.getName())) {
//            throw new IdInvalidException("role voi name: " + role.getName() + " da ton tai");
//        }
        return ResponseEntity.ok().body(this.roleService.update(role));
    }

    @GetMapping("/roles")
    @ApiMessage("fetch all role")
    public ResponseEntity<ResultPaginationDTO> getAll(
            @Filter Specification<Role> spec,
            Pageable pageable
    ) {
        return ResponseEntity.status(HttpStatus.OK).body(
                this.roleService.fetchAll(spec, pageable)
        );
    }

    @GetMapping("/roles/{id}")
    @ApiMessage("Fetch a role by id")
    public ResponseEntity<Role> fetchById(@PathVariable("id") long id) throws IdInvalidException {
        Role role = this.roleService.fetchById(id);
        if (role == null) {
            throw new IdInvalidException("role id: " + id + " khong ton tai");
        }
        return ResponseEntity.ok().body(role);
    }

    @DeleteMapping("/roles/{id}")
    @ApiMessage("Delete a role")
    public ResponseEntity<Void> delete(@PathVariable("id") long id) throws IdInvalidException {
        if (this.roleService.fetchById(id) == null) {
            throw new IdInvalidException("role voi id: " + id + " khong ton tai");
        }
        this.roleService.delete(id);
        return ResponseEntity.ok().body(null);
    }

}
