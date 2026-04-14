package com.sac.gpsolutions.services;

import com.sac.gpsolutions.models.DTOs.HotelCreateDTO;
import com.sac.gpsolutions.models.DTOs.HotelDTOShortDescription;
import com.sac.gpsolutions.models.entities.Hotel;
import com.sac.gpsolutions.repositories.HotelRepository;
import com.sac.gpsolutions.utils.HotelSpecification;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class HotelService {

    private final HotelRepository hotelRepository;

    public List<HotelDTOShortDescription> getAll() {
        return hotelRepository.findAll().stream()
                .map(this::toDTOShortDescription)
                .toList();
    }

    public Hotel getById(Long id) {
        return hotelRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Hotel not found"));
    }

    public HotelDTOShortDescription create(HotelCreateDTO hotel) {
        Hotel newHotel = new Hotel();
        newHotel.setName(hotel.getName());
        newHotel.setDescription(hotel.getDescription());
        newHotel.setBrand(hotel.getBrand());
        newHotel.setAddress(hotel.getAddress());
        newHotel.setContacts(hotel.getContacts());
        newHotel.setArrivalTime(hotel.getArrivalTime());
        return toDTOShortDescription(hotelRepository.save(newHotel));
    }

    public List<HotelDTOShortDescription> search(String name, String brand, String city, String country, String amenities) {
        return hotelRepository.findAll(
                HotelSpecification.filter(name, brand, city, country, amenities)
        ).stream()
                .map(this::toDTOShortDescription)
                .toList();
    }

    public void addAmenities(Long id, List<String> amenities) {
        Hotel hotel = getById(id);
        hotel.getAmenities().addAll(amenities);
        hotelRepository.save(hotel);
    }

    public Map<String, Long> histogram(String param) {
        return hotelRepository.findAll().stream()
                .flatMap(h -> extractValues(h, param).stream())
                .collect(Collectors.groupingBy(v -> v, Collectors.counting()));
    }

    private List<String> extractValues(Hotel h, String param) {
        return switch (param) {
            case "brand" -> List.of(h.getBrand());
            case "city" -> List.of(h.getAddress().getCity());
            case "country" -> List.of(h.getAddress().getCountry());
            case "amenities" -> h.getAmenities();
            default -> List.of();
        };
    }

    private HotelDTOShortDescription toDTOShortDescription(Hotel hotel) {
        HotelDTOShortDescription hotelDTOShortDescription = new HotelDTOShortDescription();
        hotelDTOShortDescription.setId(hotel.getId());
        hotelDTOShortDescription.setName(hotel.getName());
        hotelDTOShortDescription.setDescription(hotel.getDescription());
        String address = hotel.getAddress().getHouseNumber() +
                " " +
                hotel.getAddress().getStreet() +
                ", " +
                hotel.getAddress().getCity() +
                ", " +
                hotel.getAddress().getPostCode() +
                ", " +
                hotel.getAddress().getCountry();
        hotelDTOShortDescription.setAddress(address);
        hotelDTOShortDescription.setPhone(hotel.getContacts().getPhone());
        return hotelDTOShortDescription;
    }
}
