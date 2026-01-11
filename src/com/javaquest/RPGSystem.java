package com.javaquest;

import com.javaquest.manager.SkillManager;

/**
 * RPGシステムのメインクラス
 * HashMapの演習としてスキル管理機能をデモンストレーションする
 */
public class RPGSystem {
	/**
	 * メインメソッド
	 * SkillManagerを使用してスキルの検索と表示を実行する
	 * @param args コマンドライン引数
	 */
	public static void main(String[] args) {
        System.out.println("=== HashMap 演習 ===\n");
        
        SkillManager mgr = new SkillManager();
        
        // スキル検索
        mgr.showSkill("ファイア");
        mgr.showSkill("サンダー");
        mgr.showSkill("メテオ");  // 存在しない
        
        System.out.println();
        
        // 全スキル表示
        mgr.showAllSkills();
    }
}
