/**
 * @description: TODO
 * @author: phibu
 * @version: 1.0
 * @created: Jan 1, 2026 9:11:02 AM
 */

package com.osahaneat.controller;

import java.util.ArrayList;
import java.util.List;

import com.osahaneat.model.Category;
import com.osahaneat.model.Food;

public class Management {
	private List<Food> list;
	
	public Management() {
		this.list = new ArrayList<Food>();
	}
	
	public List<Food> getList() {
		return list;
	}


	// 
	public Food addFood(Food f) {
		if(f == null || list.contains(f)) return null;
		list.add(f);
		return f;
	}
	//
	public boolean removeFood(String foodId) {
		return list.removeIf(
				f -> f.getId().equalsIgnoreCase(foodId)
				);
	}
	//
	public Food updateFood(String foodId, String nameNew, double priceNew, 
			String descriptionNew, Category categoryNew) {
		for (int i = 0; i < list.size(); i++) {
			Food f = list.get(i);
			if(list.get(i).getId().equalsIgnoreCase(foodId)) {
				f.setName(nameNew);
				f.setPrice(priceNew);
				f.setDescription(descriptionNew);
				f.setCategory(categoryNew);
				return f;
			}
		}
		return null;
	}
}

