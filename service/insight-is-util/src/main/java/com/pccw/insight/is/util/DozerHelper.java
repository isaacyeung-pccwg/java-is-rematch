package com.pccw.insight.is.util;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.dozer.Mapper;

/**
 * Helper Class for dozer mapper
 * @author Bert
 *
 */
public class DozerHelper {

	/**
	 *  Dynamically added mapper extends map for list object. <br>
	 *  Using Type interface we can define the output type of the method. <br>
	 *  Because dozer mapper while mapping list object erase its destination list type. <br>
	 *  Usage : List<'ClassB> listB = DozerHelper.map(mapper, variableListClassA, ClassB.class); 
	 * @param mapper Dozer mapper
	 * @param source Variable containing list
	 * @param destType Class type
	 * @return
	 */
	public static <T, U> ArrayList<U> map(final Mapper mapper, final List<T> source, final Class<U> destType) {

		final ArrayList<U> dest = new ArrayList<U>();

		for (T element : source) {
			if (element == null) {
				continue;
			}
			dest.add(mapper.map(element, destType));
		}
		List s1 = new ArrayList();
		s1.add(null);
		dest.removeAll(s1);
		return dest;
	}

	public static String objectPrinter(Object a){
		ObjectMapper mapper = new ObjectMapper();
		try {
			return mapper.writerWithDefaultPrettyPrinter().writeValueAsString(a);
		} catch (Exception e) {
			return null;
		}
	}


}