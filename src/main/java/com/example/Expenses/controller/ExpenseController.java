package com.example.Expenses.controller;

import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Expenses.entity.Expense;
import com.example.Expenses.repository.ExpenseRepository;

@RestController
@RequestMapping("/api/expenses")
public class ExpenseController {
	private static final Logger logger = LoggerFactory.getLogger(ExpenseController.class);
	private final ExpenseRepository repository;
	
	public ExpenseController(ExpenseRepository repository) {
		this.repository = repository;
	}
	
	//　登録
	@PostMapping
	public void create(@RequestBody Expense expense) {
		logger.info("登録リクエストを受け付けました");
		repository.save(expense);
		logger.info("登録処理が正常に完了しました。");
	}
	
	// 全件取得
	@GetMapping
	public List<Expense> getAllList() {
		logger.info("全件取得リクエストを受け付けました");
		List<Expense> list = repository.findAll();
		logger.info("全件取得処理が正常に完了しました。件数: " + list.size() + "件");
		return list;
	}
	
	// 詳細取得
	@GetMapping("/{id}")
	public Expense getById(@PathVariable("id") Integer id) {
		logger.info("詳細取得リクエストを受け付けました。ID: " + id);
		Expense expense = repository.findById(id);
		logger.info("詳細取得処理が正常に完了しました。ID: " + id);
		return expense;
	}
	
	// 更新
	@PutMapping("/{id}")
	public void updateList(@PathVariable("id") Integer id, @RequestBody Expense expense) {
		logger.info("更新リクエストを受け付けました");
		repository.update(id, expense);
		logger.info("更新処理が正常に完了しました。");
	}
	
	// 削除
	@DeleteMapping("/{id}")
	public void deleteList(@PathVariable("id") Integer id) {
		logger.info("削除リクエストを受け付けました");
		repository.delete(id);
		logger.info("削除処理が正常に完了しました。");
	}
	
	// カテゴリ別集計
	@GetMapping("/summary")
	public List<Map<String, Object>> getSummary() {
		logger.info("カテゴリ別集計リクエストを受け付けました");
		List<Map<String, Object>> list = repository.sumByCategory();
		logger.info("カテゴリ別集計処理が正常に完了しました。件数: " + list.size() + "件");
		return list;
	}
}
