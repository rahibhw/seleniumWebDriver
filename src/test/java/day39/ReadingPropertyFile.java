package day39;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Collection;
import java.util.Properties;
import java.util.Set;

public class ReadingPropertyFile {

	public static void main(String[] args) throws IOException {
		
		//location of properties file
		FileInputStream file = new FileInputStream(System.getProperty("user.dir")+"\\data\\config.properties");
		
		//Loading properties file
		
		Properties propObj = new Properties();
		
		propObj.load(file);
		
		//Reading data from properties file
		
		String url =propObj.getProperty("appurl");
		String password= propObj.getProperty("password");
		String email = propObj.getProperty("email");
		String oId = propObj.getProperty("orderId");
		String cId = propObj.getProperty("customerId");
		
		System.out.println(url+ " "+password+ "  "+email+"  "+oId+"  "+cId);
		
		//Reading all the keys from properties file
		
		Set<String> keys= propObj.stringPropertyNames();
		System.out.println(keys); // [password, orderId, customerId, appurl, email]
		
		Set<Object> k = propObj.keySet();
		System.out.println(k);    // [password, orderId, customerId, appurl, email]
		
		Collection<Object> value= propObj.values();
		System.out.println(value); // [abcxyz, 123, 1234, https://demo.nopcommerce.com, abc@xyz.com]
		
		System.out.println(propObj.get("email"));
		file.close();
	
	}

}
