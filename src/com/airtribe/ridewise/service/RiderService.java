package com.airtribe.ridewise.service;


import com.airtribe.ridewise.model.Location;
import com.airtribe.ridewise.model.Rider;
import com.airtribe.ridewise.util.IdGenerator;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RiderService
{
    private Map<String, Rider> riders = new HashMap<>();

    public Rider registerRider(String name, Location location) {
        String id = IdGenerator.generateRiderId();
        Rider rider = new Rider(id, name, location);
        riders.put(id, rider);
        return rider;
    }

    public Rider getRider(String id) {
        return riders.get(id);
    }

    public List<Rider> getAllRiders() {
        return new ArrayList<>(riders.values());
    }
}