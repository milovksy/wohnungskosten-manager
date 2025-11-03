package com.example.wohnungskosten_manager.service;

import com.example.wohnungskosten_manager.model.Apartment;
import com.example.wohnungskosten_manager.repository.ApartmentRepository;
import org.bson.types.ObjectId;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;


@ExtendWith(MockitoExtension.class)
class ApartmentServiceTest {

    @InjectMocks
    ApartmentService service;

    @Mock
    ApartmentRepository repository;

    @Test
    void shouldReturnAllEntries() {
        Apartment apartment1 = new Apartment();
        apartment1.setDescription("description1");
        Apartment apartment2 = new Apartment();
        apartment2.setDescription("description2");
        given(repository.findAll()).willReturn(List.of(apartment1, apartment2));

        var result = service.getEntries();

        assertEquals(2, result.size());
        assertEquals("description1", result.getFirst().getDescription());
        assertEquals("description2", result.getLast().getDescription());
        verify(repository).findAll();
    }

    @Test
    void shouldReturnEntryById() {
        ObjectId id = ObjectId.get();
        Apartment apartment = new Apartment();
        apartment.setId(id);
        given(repository.findById(id)).willReturn(Optional.of(apartment));

        Apartment result = service.getEntryById(id);

        assertNotNull(result);
        assertEquals(id, result.getId());
        verify(repository).findById(id);
    }

    @Test
    void shouldDeleteEntryById() {
        ObjectId id = ObjectId.get();
        given(repository.existsById(id)).willReturn(true);

        service.deleteEntry(id);

        verify(repository).existsById(id);
        verify(repository).deleteById(id);
        verifyNoMoreInteractions(repository);
    }

    @Test
    void shouldWarnAndStillCallDeleteWhenNotExists() {
        ObjectId id = ObjectId.get();
        given(repository.existsById(id)).willReturn(false);

        service.deleteEntry(id);

        verify(repository).existsById(id);
        verify(repository).deleteById(id);
    }


    //TODO - test other service functionality.

}
