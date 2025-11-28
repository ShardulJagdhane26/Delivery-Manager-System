package com.igr.bean;

import java.util.Objects;
import java.util.Set;

public class Dish {
	
	private int dishId;
	private String dishName;
	private double cost;
	private double timeToCook;
	private Set<Location> locSetOfDish;
	
	public Dish(int dishId, String dishName, double cost, double timeToCook, Set<Location> locSetOfDish) {
		super();
		this.dishId = dishId;
		this.dishName = dishName;
		this.cost = cost;
		this.timeToCook = timeToCook;
		this.locSetOfDish = locSetOfDish;
	}

	public Dish(int dishId, String dishName, double cost, double timeToCook) {
		super();
		this.dishId = dishId;
		this.dishName = dishName;
		this.cost = cost;
		this.timeToCook = timeToCook;
	}
	
	public Dish(int dishId) {
		super();
		this.dishId = dishId;
	}

	public Dish() {
		super();
	}

	@Override
	public String toString() {
		return "Dish [dishId=" + dishId + ", dishName=" + dishName + ", cost=" + cost + ", timeToCook=" + timeToCook
				+ ", locSetOfDish=" + locSetOfDish + "]";
	}

	public int getDishId() {
		return dishId;
	}

	public void setDishId(int dishId) {
		this.dishId = dishId;
	}

	public String getDishName() {
		return dishName;
	}

	public void setDishName(String dishName) {
		this.dishName = dishName;
	}

	public double getCost() {
		return cost;
	}

	public void setCost(double cost) {
		this.cost = cost;
	}

	public double getTimeToCook() {
		return timeToCook;
	}

	public void setTimeToCook(double timeToCook) {
		this.timeToCook = timeToCook;
	}

	public Set<Location> getLocSetOfDish() {
		return locSetOfDish;
	}

	public void setLocSetOfDish(Set<Location> locSetOfDish) {
		this.locSetOfDish = locSetOfDish;
	}

	@Override
	public int hashCode() {
		return Objects.hash(dishId);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Dish other = (Dish) obj;
		return dishId == other.dishId;
	}
	
}
