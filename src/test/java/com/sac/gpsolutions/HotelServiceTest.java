package com.sac.gpsolutions;

import com.sac.gpsolutions.models.DTOs.HotelCreateDTO;
import com.sac.gpsolutions.models.DTOs.HotelDTOShortDescription;
import com.sac.gpsolutions.models.entities.Address;
import com.sac.gpsolutions.models.entities.Contacts;
import com.sac.gpsolutions.models.entities.Hotel;
import com.sac.gpsolutions.repositories.HotelRepository;
import com.sac.gpsolutions.services.HotelService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class HotelServiceTest {

    @Mock
    private HotelRepository hotelRepository;

    @InjectMocks
    private HotelService hotelService;

    private Hotel hotel;

    @BeforeEach
    void setUp() {
        hotel = new Hotel();
        hotel.setId(1L);
        hotel.setName("Test Hotel");
        hotel.setDescription("Desc");
        hotel.setBrand("Hilton");

        Address address = new Address();
        address.setCity("NY");
        address.setCountry("USA");
        address.setStreet("5th Ave");
        address.setHouseNumber("10");
        address.setPostCode("10001");

        hotel.setAddress(address);

        Contacts contacts = new Contacts();
        contacts.setPhone("+123456");
        hotel.setContacts(contacts);

        hotel.setAmenities(new java.util.ArrayList<>(List.of("WiFi")));
    }

    @Test
    void getAll_shouldReturnList() {
        when(hotelRepository.findAll()).thenReturn(List.of(hotel));

        List<HotelDTOShortDescription> result = hotelService.getAll();

        assertEquals(1, result.size());
        assertEquals("Test Hotel", result.get(0).getName());
    }

    @Test
    void getById_shouldReturnHotel() {
        when(hotelRepository.findById(1L)).thenReturn(Optional.of(hotel));

        Hotel result = hotelService.getById(1L);

        assertEquals("Test Hotel", result.getName());
    }

    @Test
    void getById_shouldThrowException() {
        when(hotelRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class,
                () -> hotelService.getById(1L));
    }

    @Test
    void create_shouldSaveHotel() {
        HotelCreateDTO dto = new HotelCreateDTO();
        dto.setName("New Hotel");
        dto.setDescription("Desc");
        dto.setBrand("Hilton");
        dto.setAddress(hotel.getAddress());
        dto.setContacts(hotel.getContacts());
        dto.setArrivalTime(hotel.getArrivalTime());

        when(hotelRepository.save(any(Hotel.class))).thenAnswer(i -> {
            Hotel h = i.getArgument(0);
            h.setId(2L);
            return h;
        });

        HotelDTOShortDescription result = hotelService.create(dto);

        assertEquals("New Hotel", result.getName());
        assertEquals(2L, result.getId());
    }

    @Test
    void addAmenities_shouldAppendAndSave() {
        when(hotelRepository.findById(1L)).thenReturn(Optional.of(hotel));

        hotelService.addAmenities(1L, List.of("Pool"));

        assertTrue(hotel.getAmenities().contains("Pool"));
        verify(hotelRepository).save(hotel);
    }

    @Test
    void histogram_shouldCountBrands() {
        when(hotelRepository.findAll()).thenReturn(List.of(hotel));

        var result = hotelService.histogram("brand");

        assertEquals(1, result.get("Hilton"));
    }
}