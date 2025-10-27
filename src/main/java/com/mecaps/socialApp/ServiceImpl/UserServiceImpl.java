package com.mecaps.socialApp.ServiceImpl;

import com.mecaps.socialApp.Entity.User;
import com.mecaps.socialApp.Exception.UserNotFoundException;
import com.mecaps.socialApp.Repository.UserRepository;
import com.mecaps.socialApp.Service.UserService;
import com.mecaps.socialApp.request.UserRequest;
import com.mecaps.socialApp.response.UserResponse;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class UserServiceImpl implements UserService {
    final private UserRepository repository;
    final private EntityManager entityManager;
    final private PasswordEncoder passwordEncoder;

    @Autowired
    public UserServiceImpl(UserRepository repository , EntityManager entityManager, PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.entityManager = entityManager;
        this.passwordEncoder = passwordEncoder;
    }
    //    public String createUser(User request){
//User user = new User();
//user.setUserName(request.getUserName());
//user.setEmail(request. getEmail());
//user.setPassword(request.getPassword());
//repository.save(user);
//return "User Created SuccesFully";
//  }
    public ResponseEntity<?> createUser(UserRequest request){
        User user = new User();
        user.setUserName(request.getUserName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        user.setRole(request.getRole());
        User save = repository.save(user);
        //return ResponseEntity.ok("User created");
        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("message", "User created Succesfully",
                "body",save,
                "success",true));
    }

    //public List<User> getUser(){
//    return repository.findAll();
//}
    public List<UserResponse> getAllUser(){
        List<User> userList = repository.findAll();
        return userList.stream().map(UserResponse::new).toList();
//    List<UserResponse> list =new ArrayList<>();
//    for(User us : userList ) {
// UserResponse userResponse = new UserResponse(us);
// list.add(userResponse);

    }
//    return list;



//    public User getByemail(String email){
//        User user = UserRepository.findByEmail(email).orElseThrow(()-> new UserNotFoundException("Email not found"));
//        return user;
//    }

    //public String getUpdate(User request, Long id){
    //   User user1 = repository.findById(id).orElseThrow(()-> new RuntimeException("Data Not Foud"));
    //user1.setUserName(request.getUserName());
    //user1.setEmail(request.getEmail());
    //user1.setPassword(request.getPassword());
    //repository.save(user1);
    //return "Data Update Succesfully";
    //}

    public UserResponse getUpdate(UserRequest request, Long id){
        User user1 = repository.findById(id).orElseThrow(()->new RuntimeException("id not found"));
        user1.setUserName(request.getUserName());
        user1.setEmail(request.getEmail());
        user1.setPassword(request.getPassword());
        User save = repository.save(user1);
        return new UserResponse(save);
    }
    public String deleteUser(Long id){
        User user1 = repository.findById(id).orElseThrow(()->new RuntimeException("Id not Found"));

        repository.delete(user1);
        return "Data Deleted Succesfully";
    }
    public List<User> getUserByNameUsingCriteriaAPI(String userName){
        CriteriaBuilder criteriaBuilder = entityManager.getCriteriaBuilder();
        CriteriaQuery<User> criteriaQuery = criteriaBuilder.createQuery(User.class);
        Root<User> root = criteriaQuery.from(User.class);
        Predicate condition = criteriaBuilder.equal(root.get("userName"), userName);
        criteriaQuery.select(root).where(condition);
        TypedQuery<User> query = entityManager.createQuery(criteriaQuery);
        return query.getResultList();


    }
}
