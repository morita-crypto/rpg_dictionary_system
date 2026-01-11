package practice;

import java.util.HashMap;
import java.util.Map;

/**
 * RPGゲームのプレイヤーの所持金管理を行うクラス
 * HashMapを使用してプレイヤー名と所持金を管理する
 */
public class MoneyManager {
	/**
	 * メインメソッド
	 * プレイヤーの所持金データを登録し、表示するデモンストレーション
	 * @param args コマンドライン引数
	 */
	public static void main(String[] args) {
        Map<String, Integer> playerMoney = new HashMap<>();
        
        // データ登録
        playerMoney.put("勇者", 1000);
        playerMoney.put("戦士", 800);
        playerMoney.put("魔法使い", 600);
        
        // 「勇者」の所持金を表示
        System.out.println("勇者の所持金: " + playerMoney.get("勇者") + "G");
        
        // 全員の所持金を表示
        System.out.println("\n=== 全員の所持金 ===");
        for (String name : playerMoney.keySet()) {
            int money = playerMoney.get(name);
            System.out.println(name + ": " + money + "G");
        }
    }
}
