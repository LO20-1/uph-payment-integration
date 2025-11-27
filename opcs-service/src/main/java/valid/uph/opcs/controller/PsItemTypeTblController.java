package valid.uph.opcs.controller;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import valid.uph.opcs.model.dto.PsItemTypeTblDto;
import valid.uph.opcs.model.request.ItemTypeRequest;
import valid.uph.opcs.service.impl.PsItemTypeTblService;

/**
 * Controller for managing PsItemTypeTbl entities.
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/opcs/sysadm/itemtype")
public class PsItemTypeTblController {

    private final PsItemTypeTblService psItemTypeTblService;

    /**
     * Get all PsItemTypeTbl records.
     *
     * @return List of PsItemTypeTblDto
     */
    @Operation(summary = "Get all Item Types")
    @GetMapping
    public ResponseEntity<List<PsItemTypeTblDto>> getAllItemTypes() {
        List<PsItemTypeTblDto> psItemTypeList = psItemTypeTblService.getAll();
        return ResponseEntity.ok(psItemTypeList);
    }

    /**
     * Get PsItemTypeTbl by ID (setId, itemType, effdt).
     *
     * @param setId The setId of the PsItemTypeTbl entity.
     * @return PsItemTypeTblDto if found, else 404.
     */
    @Operation(summary = "Get Item Type by ID",
        description = "Get an Item Type by its setId, itemType, and effective date.")
    @GetMapping("/{setId}")
    public ResponseEntity<List<PsItemTypeTblDto>> getItemTypeById(
        @PathVariable String setId) {

        List<PsItemTypeTblDto> psItemTypeTblDto = psItemTypeTblService.getByIdentity(setId);
        if (psItemTypeTblDto == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(psItemTypeTblDto);
    }

    /**
     * Create a new PsItemTypeTbl record.
     *
     * @param request The request data for creating a PsItemTypeTbl.
     * @return Created PsItemTypeTblDto.
     */
    @Operation(summary = "Create a new Item Type", description = "Create a new Item Type record.")
    @PostMapping
    public ResponseEntity<PsItemTypeTblDto> createItemType(
        @RequestBody @Valid ItemTypeRequest request) {
        PsItemTypeTblDto createdPsItemType = psItemTypeTblService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdPsItemType);
    }

    /**
     * Update an existing PsItemTypeTbl record.
     *
     * @param setId The setId of the PsItemTypeTbl entity to update.
     * @return Updated PsItemTypeTblDto if successful, else 404.
     */
    @Operation(summary = "Update an existing Item Type",
        description = "Update an existing Item Type record by its setId.")
    @PutMapping
    public ResponseEntity<List<PsItemTypeTblDto>> updateItemType(
        @PathVariable String setId,
        @RequestBody @Valid ItemTypeRequest request) {

        List<PsItemTypeTblDto> updatedPsItemType =
            psItemTypeTblService.update(setId, request);
        if (updatedPsItemType == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(updatedPsItemType);
    }

    /**
     * Delete a PsItemTypeTbl record by ID (setId, itemType, effdt).
     *
     * @param setId The setId of the PsItemTypeTbl entity to delete.
     * @return 204 No Content if deleted, else 404.
     */
    @Operation(summary = "Delete Item Type",
        description = "Delete an Item Type by its setId, itemType, and effective date.")
    @DeleteMapping
    public ResponseEntity<Void> deleteItemType(
        @PathVariable String setId) {

        psItemTypeTblService.delete(setId);
        return ResponseEntity.noContent().build();
    }
}
