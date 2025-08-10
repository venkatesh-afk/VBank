package com.example.VBank.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.VBank.entity.User;
import com.example.VBank.repository.UserRepository;
import com.example.VBank.service.UserService;

@Service
public class UserServiceImpl implements UserService{

    @Autowired
    private UserRepository userRepository;

    @Override
    public User saveUser(User user) {
        if(user.getId()==null){
            user.setBalance(0.00);
            user = userRepository.save(user);
            user.setAccNumber("190903000" + user.getId());
        }else{
            User existingUser = userRepository.findById(user.getId()).orElse(null);
            if(existingUser != null){
                user.setAccNumber(existingUser.getAccNumber());
                user.setBalance(existingUser.getBalance());
            }
        }
        return userRepository.save(user);
    }

    @Override
    public List<User> getAllUser() {
        return userRepository.findAll();
    }

    @Override
	public void deleteUserById(Long id) {
		if (userRepository.existsById(id)) {
            userRepository.deleteById(id);
        }
	}

    @Override
    public User getUserById(Long id) {
        return userRepository.findById(id).orElse(null);
    }

    @Override
    public User getUserByAccNumber(String accNumber) {
        return userRepository.findByAccNumber(accNumber);
    }
    
}
