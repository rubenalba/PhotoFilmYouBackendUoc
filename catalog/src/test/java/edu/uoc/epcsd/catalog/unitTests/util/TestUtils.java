package edu.uoc.epcsd.catalog.unitTests.util;

import java.util.Random;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

import edu.uoc.epcsd.catalog.domain.ItemStatus;
import lombok.Builder;

public class TestUtils {

	
		public static class ItemUnitTest{						
			public static final String SERIAL_NUMBER = "string1";		    
			public static final ItemStatus STATUS = ItemStatus.NON_OPERATIONAL;		    
			public static final Long PRODUCT_ID = (long) 1;
		}
		
		public static class ProductCatalogServiceUnitTest{														
			public static Long ID_PRODUCT = (long) 1;		   
			public static String NAME_PRODUCT = "Canon 500D";		    
			public static String DESCRIPTION_PRODUCT = "Cámara de fotos Canon 500D";
			public static final Double DAILY_PRICE = (double) 100;
			public static final String BRAND = "Canon";
			public static final String MODEL = "500D";
			public static final Long CATEGORY_ID = (long) 2;
			
			public static final long NON_EXISTENT_ID = -999L;
		}

}
