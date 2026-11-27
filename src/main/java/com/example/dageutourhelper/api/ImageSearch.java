package com.example.dageutourhelper.api;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class ImageSearch {
    List<String> imgSrcs = new ArrayList<>();

    public List<String> searchImg(String name){
        imgSrcs.clear();
        String img = null;
        try {
            NaverSearchApi searchUtil = new NaverSearchApi();
            String response = searchUtil.search(name);
            JSONObject jsonObject = (JSONObject) new JSONParser().parse(response.toString());

            Long cnt = null;
            if(jsonObject.get("total") != null) cnt = (Long) jsonObject.get("total");

            if(cnt == null || cnt == 0){
                imgSrcs.add(null);
            } else {
                JSONArray items = (JSONArray) jsonObject.get("items");
                if(items.size() == 0){
                    imgSrcs.add(null);
                } else if (items.size()>0 && items.size() < 5){
                    for(int i = 0; i < items.size(); i ++){
                        JSONObject link = (JSONObject) items.get(i);
                        img = (String) link.get("link");
                        imgSrcs.add(img);
                    }
                } else {
                    for(int i = 0; i < 5; i ++){
                        JSONObject link = (JSONObject) items.get(i);
                        img = (String) link.get("link");
                        imgSrcs.add(img);
                    }
                }
                return imgSrcs;
            }
        } catch(Exception e){
            e.printStackTrace();
            imgSrcs.add(null);
            return imgSrcs;
        }
        return imgSrcs;
    }
}

