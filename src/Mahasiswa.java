import java.util.*;

public class Mahasiswa {
    public static void main(String[] args){
        List<String> dataList = new ArrayList<>();
        dataList.add("Joko");
        dataList.add("Budi");
        dataList.add("Rina");

        dataList.remove("budi");

        System.out.println("Data List: " + dataList);

        Set<String> dataSet = new HashSet<>();
        dataSet.add("Joko");
        dataList.add("Budi");
        dataSet.add("Rina");
        dataList.add("Rina");

        dataSet.remove("budi");

        System.out.println("Data Set: " + dataSet);

        //set1
        Set<String> dataSet1 = new HashSet<>();
        dataSet1.add("Joko");
        dataSet1.add("Budi");
        dataSet1.add("Miya");
        dataSet1.add("Rina");
        dataSet1.add("Rina");


        dataSet.remove("budi");

        System.out.println("Data Set: " + dataSet1);


        //set2
        Set<String> dataSet2 = new TreeSet<>();
        dataSet2.add("Joko");
        dataSet2.add("Budi");
        dataSet2.add("Miya");
        dataSet2.add("Rina");
        dataSet2.add("Rina");

        System.out.println("Data Set: " + dataSet2);


        //
        Map<String,Integer> stokBuah = new HashMap<>();
        stokBuah.put("apel", 50);
        stokBuah.put("mangga", 150);

        stokBuah.remove(key: "apel");
        System.out.println("Stok apel: " + stokBuah.get("apel"));
        System.out.println("Stok apel: " + stokBuah.get("mangga"));
    }

}
