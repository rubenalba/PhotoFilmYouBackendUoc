package edu.uoc.epcsd.catalog.unitTests;

import edu.uoc.epcsd.catalog.domain.Item;
import edu.uoc.epcsd.catalog.domain.ItemStatus;
import edu.uoc.epcsd.catalog.unitTests.util.TestUtils;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ItemUnitTest {

    @Test
    public void testItemNonOperationalStatus() {
        // Arrange        
        Item item = Item.builder()
    			.serialNumber(TestUtils.ItemUnitTest.SERIAL_NUMBER)
    			.status(TestUtils.ItemUnitTest.STATUS)    			
    			.productId(TestUtils.ItemUnitTest.PRODUCT_ID)
    			.build();        

        // Assert                      
        assertThat(item.getStatus()).isNotNull();
        assertEquals(ItemStatus.NON_OPERATIONAL, item.getStatus());
    }
}
