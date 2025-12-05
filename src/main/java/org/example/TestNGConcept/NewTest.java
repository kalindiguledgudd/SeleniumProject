//package org.example.TestNGConcept;
//
//import org.testng.annotations.DataProvider;
//import org.testng.annotations.Test;
//
//import java.util.ArrayList;
//import java.util.Iterator;
//import java.util.List;
//
//public class NewTest {
//    @Test(dataProvider = "names")
//    public void test1(Object[] s) {
//        System.out.println(s[0]+"-->"+s[1]);
//    }
//
////    @Test(groups= {"regression","sanity", "windows.sanity", "ios.sanity"})
////    public void test2() {
////        System.out.println("test2");
////    }
////
////    @Test
////    public void test3() {
////        System.out.println("test3");
////    }
////
//    @DataProvider(name = "names",indices = {0})
//    public Iterator<Object[]> nameTest(){
//        List<Object[]> data = new ArrayList<>();
//        data.add(new Object[]{"Kali",1});
//        data.add(new Object[]{"Kamal",2});
//        return data.iterator();
//    }
//}
//
