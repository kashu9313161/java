package keshav.RecursionArray;

import java.util.ArrayList;

public class LinearSearch {
    static void main() {
        int[] arr ={1,3,6,18,15,9,15};
        System.out.println(search(arr,18,0));

        searchAllIndex(arr,15,0);
        System.out.println(list);

        ArrayList<Integer> ans = searchAlIndex(arr, 15,0, new ArrayList<>());
        System.out.println(ans);
    }
    static boolean search(int[] arr, int target, int index){
        if(index == arr.length){
            return false;
        }
        return arr[index] == target || search(arr, target, index +1);
    }
    static int searchIndex(int[] arr, int target, int index){
        if(index == arr.length){
            return -1;
        }
        if(arr[index] == target){
            return index;
        }else{
            return searchIndex(arr, target, index +1);
        }

    }

    static ArrayList<Integer> list = new ArrayList<>();
    static void searchAllIndex(int[] arr, int target, int index){
        if(index == arr.length){
            return;
        }
        if(arr[index] == target) {
            list.add(index);
        }
        searchAllIndex(arr,target,index+1);
    }


    static ArrayList<Integer> searchAlIndex(int[] arr, int target, int index, ArrayList<Integer> list){
        if(index == arr.length){
            return list;
        }
        if(arr[index] == target) {
            list.add(index);
        }
        return searchAlIndex(arr,target,index+1,list);
    }

    static ArrayList<Integer> searchAlIndex2(int[] arr, int target, int index){
        ArrayList<Integer> list = new ArrayList<>();
        if(index == arr.length){
            return list;
        }
//        this will contain answer for that function call only
        if(arr[index] == target) {
            list.add(index);
        }
        ArrayList<Integer> ansFromBelowCalls = searchAlIndex2(arr,target,index+1);
        list.addAll(ansFromBelowCalls);
        return list;
    }
}