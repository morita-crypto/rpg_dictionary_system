package com.javaquest.model;

/**
 * RPGゲームのスキルを表すクラス
 * スキル名、MPコスト、威力の情報を保持する
 */
public class Skill {
	private String name;
	private int mpCost;
	private int power;

	/**
	 * Skillクラスのコンストラクタ
	 * @param name スキル名
	 * @param mpCost MPコスト
	 * @param power スキルの威力
	 */
	public Skill(String name, int mpCost, int power) {
		this.name = name;
		this.mpCost = mpCost;
		this.power = power;
	}

	/**
	 * スキル名を取得する
	 * @return スキル名
	 */
	public String getName() { return name; }

	/**
	 * スキルの詳細情報を文字列で取得する
	 * @return スキル名、威力、MPコストを含む情報文字列
	 */
	public String getInfo() {
		return name + " (威力:" + power + " MP:" + mpCost + ")";
	}
}
