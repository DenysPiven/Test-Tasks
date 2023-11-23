package com.sysaid.assignment.domain;

import java.io.Serializable;
import java.util.Objects;

public class Task implements Serializable {

	private static final long serialVersionUID = 1L;

	private String key;
	private String type;
	private String activity;
	private Float accessibility;
	private Integer participants;
	private Float price;
	private String link;
	private Integer rating;

	public Task(){
	}

	public Task(Task task) {
		this.key = task.getKey();
		this.type = task.getType();
		this.activity = task.getActivity();
		this.accessibility = task.getAccessibility();
		this.participants = task.getParticipants();
		this.price = task.getPrice();
		this.link = task.getLink();
		this.rating = task.getRating();
	}

	public String getKey() {
		return key;
	}

	public void setKey(String key) {
		this.key = key;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getActivity() {
		return activity;
	}

	public void setActivity(String activity) {
		this.activity = activity;
	}

	public Float getAccessibility() {
		return accessibility;
	}

	public void setAccessibility(Float accessibility) {
		this.accessibility = accessibility;
	}

	public Integer getParticipants() {
		return participants;
	}

	public void setParticipants(Integer participants) {
		this.participants = participants;
	}

	public Float getPrice() {
		return price;
	}

	public void setPrice(Float price) {
		this.price = price;
	}

	public String getLink() {
		return link;
	}

	public void setLink(String link) {
		this.link = link;
	}

	public int getRating() {
		return rating != null ? rating : 0;
	}

	public void setRating(Integer rating) {
		this.rating = rating;
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) return true;
		if (o == null || getClass() != o.getClass()) return false;
		Task task = (Task) o;
		return Objects.equals(key, task.key);
	}

	@Override
	public int hashCode() {
		return Objects.hash(key);
	}

	@Override
	public String toString() {
		return "Task{" +
				"key='" + this.getKey() + '\'' +
				", type='" + this.getType() + '\'' +
				", activity='" + this.getActivity() + '\'' +
				", accessibility=" + this.getAccessibility() +
				", participants=" + this.getParticipants() +
				", price=" + this.getPrice() +
				", link='" + this.getLink() + '\'' +
				", rating='" + this.getRating() +
				'}';
	}
}
