package tamascope;

import org.teavm.jso.JSExport;

import swisseph.SweDate;
import swisseph.SwissEph;

import java.util.Arrays;

public class Calcurator {
    public static void main(String[] args) {
    }
    
    /**
     * ハウス計算
     * @param year 年
     * @param month 月
     * @param day 日
     * @param hour 時
     * @param minute 分
     * @param TD 時差
     * @param longitude 経度
     * @param latitude 緯度
     * @param iflag ハウスの種類
     * @return
     * 
     * @note ドキュメント http://th-mack.de/download/swisseph-doc/
     */
    @JSExport
    public static String getCusp(int year, int month, int day, int hour, int minute, double TD, double longitude, double latitude, int type) {
    	// 日付を変換
    	SweDate sd = getSweDate(year, month, day, hour, minute, TD);
    	SwissEph sw = new SwissEph();
    	double cusp[] = new double[13];
    	double ascmc[] = new double[10];
    	sw.swe_houses(sd.getJulDay(), 0, latitude, longitude, type, cusp, ascmc);
    	
        String json = String.format("{\"cusp\":[%f,%f,%f,%f,%f,%f,%f,%f,%f,%f,%f,%f],\"asc\":%f,\"mc\":%f,\"armc\":%f,\"vertex\":%f}",
            cusp[1],cusp[2],cusp[3],cusp[4],cusp[5],cusp[6],cusp[7],cusp[8],cusp[9],cusp[10],cusp[11],cusp[12],
            ascmc[0],ascmc[1],ascmc[2],ascmc[3]
        );
    	
        return json;
    }

    @JSExport
    public static String getBodies(int year, int month, int day, int hour, int minute, double TD, double longitude, double latitude, String[] targets) {
        return null;
    }
    
    /**
     * ユリウス日を取得する
     * @param year 年
     * @param month 月
     * @param day 日
     * @param hour 時
     * @param minute 分
     * @param TD 時差
     * @return SweDate
     */
    private static SweDate getSweDate(int year, int month, int day, int hour, int minute, double TD) {
		double h = hour + (minute / 60.) - TD;
		return new SweDate(year, month, day, h);
    }

    public static String test(String input) {
        return input;
    }
}
