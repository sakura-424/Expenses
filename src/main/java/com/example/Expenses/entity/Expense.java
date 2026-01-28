package com.example.Expenses.entity;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Expense {
	private Integer id; // 主キー
	private String title; //　用途
	private Integer amount; // 金額
	private String category; // カテゴリ
	@JsonProperty("payment_date")
	private LocalDate paymentDate; // 記録した日
	private String memo; // メモ
	
	public Expense() {}
	
	public Expense(Integer id, String title, Integer amount, String category, LocalDate paymentDate, String memo) {
		this.id = id;
		this.title = title;
		this.amount = amount;
		this.category = category;
		this.paymentDate = paymentDate;
		this.memo = memo;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public Integer getAmount() {
		return amount;
	}

	public void setAmount(Integer amount) {
		this.amount = amount;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public LocalDate getPaymentDate() {
		return paymentDate;
	}

	public void setPaymentDate(LocalDate paymentDate) {
		this.paymentDate = paymentDate;
	}

	public String getMemo() {
		return memo;
	}

	public void setMemo(String memo) {
		this.memo = memo;
	}
}
