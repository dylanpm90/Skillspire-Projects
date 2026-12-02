package net.skillspire.relationships;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
// TODO: Add ParameterizedTest, CsvSource and ValueSource imports for the tests below.
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class TeslaServiceTest {
    private final VehicleRepository repo = mock(VehicleRepository.class);
    private final TeslaService teslaService = new TeslaService(repo);

    @Test
    void unlocksExistingVehicle() {
        when(repo.findById(1L)).thenReturn(Optional.of(new Vehicle("Model 3", 2022)));
        assertEquals("Unlocked Model 3", teslaService.unlockVehicle(1L));
        verify(repo).findById(1L);
    }

    // TODO: testTeslaModels: @ParameterizedTest + @CsvSource with Model S/2021,
    // Model 3/2022 and Model Y/2023; construct Vehicle, assert both getters.
    @ParameterizedTest
    @CsvSource({"Model S,2021", "Model 3,2022", "Model Y,2023"})
    void testTeslaModels(String model, int year) {
        Vehicle vehicle = new Vehicle(model, year);
        assertEquals(model, vehicle.getModel());
        assertEquals(year, vehicle.getYear());
    }


    // TODO: testUnlockInvalidId: @ValueSource(longs = {-1, 0}); assertThrows
    // IllegalArgumentException, assert "Invalid vehicle ID", verifyNoInteractions(repo).
    @ParameterizedTest
    @ValueSource(longs = {-1, 0})
    void testUnlockInvalidId(long id) {
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class, () -> teslaService.unlockVehicle(id));
        assertEquals("Invalid vehicle ID", ex.getMessage());
        verifyNoInteractions(repo);
    }


    // TODO: testUnlockNullId: separate @Test; assert the same type/message and no lookup.

    @Test
    void testUnlockNullId() {
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class, () -> teslaService.unlockVehicle(null));
        assertEquals("Invalid vehicle ID", ex.getMessage());
        verifyNoInteractions(repo);
    }


    // TODO: testUnlockNonExistentVehicle: stub 999L to Optional.empty(), assert
    // VehicleNotFoundException + "Vehicle not found", and verify findById(999L).
    @Test
    void testUnlockNonExistentVehicle() {
        when(repo.findById(999L)).thenReturn(Optional.empty());
        VehicleNotFoundException ex = assertThrows(
                VehicleNotFoundException.class, () -> teslaService.unlockVehicle(999L));
        assertEquals("Vehicle not found", ex.getMessage());
        verify(repo).findById(999L);
    }
}
