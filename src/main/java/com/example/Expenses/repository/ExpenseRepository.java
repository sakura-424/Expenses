package com.example.Expenses.repository;

import java.util.List;
import java.util.Map;

import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.example.Expenses.entity.Expense;

@Repository
public class ExpenseRepository {
	private final JdbcTemplate jdbcTemplate;
	
	public ExpenseRepository(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}
	
	// 登録
	public int save(Expense expense) {
		String sql = "INSERT INTO expenses (title, amount, category, payment_date, memo) VALUES (?, ?, ?, ?, ?)";
		return jdbcTemplate.update(sql, expense.getTitle(), expense.getAmount(), expense.getCategory(), expense.getPaymentDate(), expense.getMemo());
	}
	
	// 全件取得
	public List<Expense> findAll() {
		String sql = "SELECT * FROM expenses";
		return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Expense.class));
	}
	
	// 詳細取得
	public Expense findById(Integer id) {
		String sql = "SELECT * FROM expenses WHERE id = ?";
		return jdbcTemplate.queryForObject(sql, new BeanPropertyRowMapper<>(Expense.class), id);
	}
	
	// 更新
	public void update(Integer id, Expense expense) {
		String sql = "UPDATE expenses SET title = ?, amount = ?, category = ?, payment_date = ?, memo = ? WHERE id = ?";
		jdbcTemplate.update(sql, expense.getTitle(), expense.getAmount(), expense.getCategory(), expense.getPaymentDate(), expense.getMemo(), id);
	}
	
	// 削除
	public void delete(Integer id) {
		String sql = "DELETE FROM expenses WHERE id = ?";
		jdbcTemplate.update(sql, id);
	}
	
	// カテゴリ別取得d
	public List<Map<String, Object>> sumByCategory() {
		String sql = "SELECT category, SUM(amount) AS total FROM expenses GROUP BY category";
		return jdbcTemplate.queryForList(sql);
	}
 }
