package com.mecaps.socialApp.ServiceImpl;

import com.mecaps.socialApp.Entity.User;
import com.mecaps.socialApp.Repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class UserTest {
    @Autowired
    private  UserRepository userRepository;
    @Test
    public void findById(){

        Optional<User> byId = userRepository.findById(1l);
        assertEquals("toseef",byId.get().getUserName());

        assertEquals("toseef",byId.get().getEmail());
        assertNotNull(byId.get().getUserName());
    }
    @Test
    public void assertNullAndNot(){
        String name = null;
        String name1 = "md";
        assertNotNull(name1);
        assertNull(name);
    }
@Test
    public void assertIterable(){
    List<String> target = List.of("A","B","c","D");
    List<String> actual = List.of("A","B","c","D");

    assertIterableEquals(target,actual);
}

@Test
    public void assertSameAndNot(){
        String obj1 = "Md";
        String obj2 = obj1;
        String obj3 = new String(obj1);
assertSame(obj1,obj2);
assertNotSame(obj1,obj3);
}
@Test
    public void arrayEquals(){
        int [] arr = {1,2,3};
        int [] arr1 = {1,2,3,4};
        assertArrayEquals(arr1,arr);

}


}
