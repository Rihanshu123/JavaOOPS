package com.example.LLDProjects.RateLimiter.V1;

import java.util.Objects;

public class RequestKey {
    private final String clientId;
    private final String resourceId;
    public RequestKey(String clientId, String resourceId) {
        this.clientId = clientId;
        this.resourceId = resourceId;
    }
    public String getClientId(){
        return clientId;
    }
    public String getResourceId(){
        return resourceId;
    }
    @Override 
    public boolean equals(Object obj){
        if(this == obj) return true;
        if(!(obj instanceof RequestKey)) return false;
        RequestKey other = (RequestKey)obj;
        return Objects.equals(clientId, other.clientId) &&
        Objects.equals(resourceId, other.resourceId);
    }
    @Override
    public int hashCode() {
        return Objects.hash(clientId, resourceId);
    }
    
    /*Important interview concept: Why did we override equals() and hashCode()?
    Because we are using RequestKey as a HashMap key.
    Two separately created objects with the same clientId and resourceId should represent the same logical key.
    Otherwise, our HashMap might maintain duplicate entries for the same client-resource combination.*/
}
