package com.ninza.crm.generic.fileutility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertyFileUtility {
	
	public String toGetDataFromProperties(String key) throws IOException
	{
		
		FileInputStream fs=new FileInputStream("./src/test/resources/commondata.properties");
		
		Properties ps=new Properties();
		
		ps.load(fs);
		
		String value=ps.getProperty(key);
		
		return value;
	}

}
