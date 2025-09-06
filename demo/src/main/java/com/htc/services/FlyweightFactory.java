/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.htc.services;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 *
 * @author admin
 */
public class FlyweightFactory {
    public static final Map<String, List> cachedData = new HashMap<>();
    
    public static <E> List<E> getData(BaseServices s, String key) throws SQLException{
        if(cachedData.containsKey(key))
            return cachedData.get(key);
        List<E> res = s.list();
        cachedData.put(key, res);
        return res;
    }
}
