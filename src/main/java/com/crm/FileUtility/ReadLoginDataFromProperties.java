package com.crm.FileUtility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ReadLoginDataFromProperties {
	public static String propertiesFile(String key) throws IOException 
	{
		Properties prop=new Properties();
		FileInputStream fis=new FileInputStream("D:\\Automation\\com.crm.OrangeHrmENE\\src\\test\\resources\\Reports\\LoginData.properties");
		prop.load(fis);
		String data=prop.getProperty(key);
		return data; 
	}

}
