package com.exemple.demo.infrastructure.repository.interfaces;

import com.exemple.demo.domain.entity.User;

import reactor.core.publisher.Mono;

public interface IUserRepository {
    Mono<User> save(User user);
    
    /**
     * Kiểm tra xem username đã tồn tại trong hệ thống chưa
     * 
     * @param username username cần kiểm tra
     * @return Mono<Boolean> true nếu username đã tồn tại, false nếu chưa
     */
    Mono<Boolean> existsByUsername(String username);
    
    /**
     * Kiểm tra xem email đã tồn tại trong hệ thống chưa
     * 
     * @param email email cần kiểm tra
     * @return Mono<Boolean> true nếu email đã tồn tại, false nếu chưa
     */
    Mono<Boolean> existsByEmail(String email);
}
