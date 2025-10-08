package com.example.provider.shared.util;

import org.springframework.stereotype.Component;

import java.util.Random;

@Component
public class RandomSource {
    private final Random random;

    public RandomSource() { this.random = new Random(); }

    public double nextDouble() { return random.nextDouble(); }
}

