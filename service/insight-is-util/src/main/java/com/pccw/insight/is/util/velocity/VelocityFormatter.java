package com.pccw.insight.is.util.velocity;

import java.io.StringWriter;
import java.util.Map;

import org.apache.velocity.Template;
import org.apache.velocity.VelocityContext;
import org.apache.velocity.app.VelocityEngine;
import org.apache.velocity.runtime.RuntimeConstants;
import org.apache.velocity.runtime.resource.loader.ClasspathResourceLoader;

public class VelocityFormatter {

	/**
	 * Map Velocity file and return String.
	 * @param map  A HashMap with replacing key and values in velocity files. 
	 * @param filepath
	 * @return
	 */
	public static String mapString(Map<String,Object> map, String filepath){
		VelocityEngine ve = new VelocityEngine();
		ve.setProperty(RuntimeConstants.RESOURCE_LOADER, "classpath");
		ve.setProperty("classpath.resource.loader.class", ClasspathResourceLoader.class.getName());
		//ve.setProperty("input.encoding", "UTF-8");
		//ve.setProperty("output.encoding", "UTF-8");
		ve.init();
		Template t = ve.getTemplate(filepath, "UTF-8");
		/*  create a context and add data */
		VelocityContext context = new VelocityContext();
		for (Map.Entry<String, Object> entry : map.entrySet())
		{
			context.put(entry.getKey(), entry.getValue());
		}
		StringWriter writer = new StringWriter();
		t.merge( context, writer );
		String result = writer.toString();     
		return result;     
	}
}
