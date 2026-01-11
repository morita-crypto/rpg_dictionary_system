package com.javaquest.manager;

import java.util.HashMap;
import java.util.Map;

import com.javaquest.model.Skill;

/**
 * RPGゲームのスキル管理を行うクラス
 * スキルの登録、取得、表示機能を提供する
 */
public class SkillManager {
	private Map<String, Skill> skills;

	/**
	 * SkillManagerのコンストラクタ
	 * 初期スキル（ファイア、サンダー、ヒール）を登録する
	 */
	public SkillManager() {
		this.skills = new HashMap<>();
		// 初期スキルを3つだけ登録
		skills.put("ファイア", new Skill("ファイア", 10, 50));
		skills.put("サンダー", new Skill("サンダー", 15, 70));
		skills.put("ヒール", new Skill("ヒール", 8, 40));
	}

	/**
	 * 指定された名前のスキルを取得する
	 * @param name スキル名
	 * @return 該当するSkillオブジェクト、存在しない場合はnull
	 */
	public Skill getSkill(String name) {
		return skills.get(name);
	}

	/**
	 * 指定された名前のスキルが存在するかを確認する
	 * @param name スキル名
	 * @return スキルが存在する場合true、存在しない場合false
	 */
	public boolean hasSkill(String name) {
		return skills.containsKey(name);
	}

	/**
	 * 指定されたスキルの情報を表示する
	 * スキルが存在しない場合はエラーメッセージを表示する
	 * @param name 表示するスキル名
	 */
	public void showSkill(String name) {
		if (hasSkill(name)) {
			System.out.println("📖 " + getSkill(name).getInfo());
		} else {
			System.out.println("❌ スキル「" + name + "」は未登録です");
		}
	}

	/**
	 * 登録されている全スキルの情報を表示する
	 */
	public void showAllSkills() {
		System.out.println("=== スキル一覧 ===");
		for (Skill skill : skills.values()) {
			System.out.println("  " + skill.getInfo());
		}
	}
}
