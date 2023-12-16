package edu.uoc.epcsd.catalog.unitTests;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import edu.uoc.epcsd.catalog.domain.Item;
import edu.uoc.epcsd.catalog.domain.ItemStatus;
import edu.uoc.epcsd.catalog.domain.repository.ItemRepository;
import edu.uoc.epcsd.catalog.domain.service.ItemServiceImpl;
import edu.uoc.epcsd.catalog.infrastructure.kafka.KafkaConstants;
import edu.uoc.epcsd.catalog.infrastructure.kafka.ProductMessage;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.springframework.kafka.core.KafkaTemplate;

public class ItemServiceImplUnitTest {


  private ItemRepository itemRepository =  mock(ItemRepository.class);;


  private KafkaTemplate<String, ProductMessage> productKafkaTemplate =  mock(KafkaTemplate.class);

  private ItemServiceImpl itemService = new ItemServiceImpl(itemRepository,productKafkaTemplate);

  private Item item1 = new Item("Test Item 1",ItemStatus.OPERATIONAL, 1L);
  private Item item2 = new Item("Test Item 2",ItemStatus.OPERATIONAL, 1L);

  private String WRONG_SERIAL_NUMBER = "no serial";

  @Test
  void findAllItems_ShouldReturnListOfItems() {


    List<Item> expectedItems = List.of(item1, item2);

    when(itemRepository.findAllItems()).thenReturn(expectedItems);
    
    List<Item> actualItems = itemService.findAllItems();
    
    assertEquals(expectedItems, actualItems);
  }

  @Test
  void findBySerialNumber_ShouldReturnItemIfExists() {

    String serialNumber = "SN1";


    when(itemRepository.findBySerialNumber(serialNumber)).thenReturn(Optional.of(item1));

  
    Optional<Item> actualItem = itemService.findBySerialNumber(serialNumber);

    
    assertTrue(actualItem.isPresent());
    assertEquals(item1, actualItem.get());
  }

  @Test
  void findBySerialNumber_ShouldReturnEmptyOptionalIfItemDoesNotExist() {

    String serialNumber = "SN1";

    when(itemRepository.findBySerialNumber(serialNumber)).thenReturn(Optional.empty());

  
    Optional<Item> actualItem = itemService.findBySerialNumber(serialNumber);

    
    assertTrue(actualItem.isEmpty());
  }

  @Test
  void createItem_ShouldCreateItemAndSendKafkaMessage() {

    Long productId = 1L;
    String serialNumber = "SN1";
    Item expectedItem = Item.builder().productId(productId).serialNumber(serialNumber).build();

    when(itemRepository.createItem(expectedItem)).thenReturn(serialNumber);

  
    String result = itemService.createItem(productId, serialNumber);

    
    assertEquals(serialNumber, result);
    verify(productKafkaTemplate).send(eq(KafkaConstants.PRODUCT_TOPIC + KafkaConstants.SEPARATOR + KafkaConstants.UNIT_AVAILABLE), any(ProductMessage.class));
  }

  @Test
  void setOperational_ShouldSetOperationalStatusAndSendKafkaMessageIfChanged() {

    String serialNumber = "SN1";
    Item existingItem = Item.builder().serialNumber(serialNumber).status(ItemStatus.NON_OPERATIONAL).build();
    Item updatedItem = Item.builder().serialNumber(serialNumber).status(ItemStatus.OPERATIONAL).build();

    when(itemRepository.findBySerialNumber(serialNumber)).thenReturn(Optional.of(existingItem));
    when(itemRepository.save(updatedItem)).thenReturn(updatedItem);

  
    Item result = itemService.setOperational(serialNumber, true);

    
    assertEquals(updatedItem, result);
    verify(productKafkaTemplate).send(eq(KafkaConstants.PRODUCT_TOPIC + KafkaConstants.SEPARATOR + KafkaConstants.UNIT_AVAILABLE), any(ProductMessage.class));
  }

  @Test
  void setOperational_ShouldNotSendKafkaMessageIfStatusNotChanged() {

    String serialNumber = "serial number";
    Item existingItem = Item.builder().serialNumber(serialNumber).status(ItemStatus.OPERATIONAL).build();

    when(itemRepository.findBySerialNumber(serialNumber)).thenReturn(Optional.of(existingItem));

  
    Item result = itemService.setOperational(serialNumber, true);

    
    assertEquals(existingItem, result);
    verify(productKafkaTemplate, never()).send(anyString(), any());
  }
}
