package practice;

import java.util.HashMap;
import java.util.Map;

/**
 * RPGゲームのスキルレベル管理を行うクラス
 * HashMapを使用してスキル名とレベルを管理し、レベルアップ機能をデモンストレーションする
 */
public class SkillLevelManager {
	/**
	 * メインメソッド
	 * スキルレベルの初期化、表示、レベルアップを実行する
	 * @param args コマンドライン引数
	 */
	public static void main(String[] args) {
        Map<String, Integer> skillLevels = new HashMap<>();
        
        // スキル登録
        skillLevels.put("ファイア", 3);
        skillLevels.put("サンダー", 2);
        skillLevels.put("ブリザド", 1);
        
        System.out.println("【初期状態】");
        displaySkills(skillLevels);
        
        // ファイアのレベルアップ
        skillLevels.put("ファイア", 4);
        System.out.println("\n🔥 ファイアがレベルアップ！\n");
        
        System.out.println("【レベルアップ後】");
        displaySkills(skillLevels);
    }
    
    /**
     * スキル情報を表示するプライベートメソッド
     * @param skills スキル名とレベルのマップ
     */
    private static void displaySkills(Map<String, Integer> skills) {
        for (String skillName : skills.keySet()) {
            int level = skills.get(skillName);
            System.out.println(skillName + " Lv." + level);
        }
    }
}
