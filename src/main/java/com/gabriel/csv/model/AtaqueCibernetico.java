package com.gabriel.csv.model;

import java.time.LocalDateTime;

public class AtaqueCibernetico {

    private LocalDateTime timestamp;
    private String sourceIpAddress;
    private String destinationIpAddress;
    private Integer sourcePort;
    private Integer destinationPort;
    private String protocol;
    private Integer packetLength;
    private String packetType;
    private String trafficType;
    private String payloadData;
    private String malwareIndicators;
    private Double anomalyScores;
    private String alertsWarnings;
    private String attackType;
    private String attackSignature;
    private String actionTaken;
    private String severityLevel;
    private String userInformation;
    private String deviceInformation;
    private String networkSegment;
    private String geoLocationData;
    private String proxyInformation;
    private String firewallLogs;
    private String idsIpsAlerts;
    private String logSource;
    
    public AtaqueCibernetico() {
    }

    public AtaqueCibernetico(LocalDateTime timestamp, String sourceIpAddress, String destinationIpAddress,
                             Integer sourcePort, Integer destinationPort, String protocol, Integer packetLength,
                             String packetType, String trafficType, String payloadData, String malwareIndicators,
                             Double anomalyScores, String alertsWarnings, String attackType, String attackSignature,
                             String actionTaken, String severityLevel, String userInformation, String deviceInformation,
                             String networkSegment, String geoLocationData, String proxyInformation,
                             String firewallLogs, String idsIpsAlerts, String logSource) {
        this.timestamp = timestamp;
        this.sourceIpAddress = sourceIpAddress;
        this.destinationIpAddress = destinationIpAddress;
        this.sourcePort = sourcePort;
        this.destinationPort = destinationPort;
        this.protocol = protocol;
        this.packetLength = packetLength;
        this.packetType = packetType;
        this.trafficType = trafficType;
        this.payloadData = payloadData;
        this.malwareIndicators = malwareIndicators;
        this.anomalyScores = anomalyScores;
        this.alertsWarnings = alertsWarnings;
        this.attackType = attackType;
        this.attackSignature = attackSignature;
        this.actionTaken = actionTaken;
        this.severityLevel = severityLevel;
        this.userInformation = userInformation;
        this.deviceInformation = deviceInformation;
        this.networkSegment = networkSegment;
        this.geoLocationData = geoLocationData;
        this.proxyInformation = proxyInformation;
        this.firewallLogs = firewallLogs;
        this.idsIpsAlerts = idsIpsAlerts;
        this.logSource = logSource;
    }

    public LocalDateTime getTimestamp() { 
        return timestamp; }

    public String getSourceIpAddress() { 
        return sourceIpAddress; }

    public String getDestinationIpAddress() { 
        return destinationIpAddress; }

    public Integer getSourcePort() { 
        return sourcePort; }

    public Integer getDestinationPort() { 
        return destinationPort; }

    public String getProtocol() {
         return protocol; }

    public Integer getPacketLength() { 
        return packetLength; }

    public String getPacketType() { 
        return packetType; }

    public String getTrafficType() { 
        return trafficType; }

    public String getPayloadData() { 
        return payloadData; }

    public String getMalwareIndicators() { 
        return malwareIndicators; }

    public Double getAnomalyScores() {
         return anomalyScores; }

    public String getAlertsWarnings() { 
        return alertsWarnings; }

    public String getAttackType() { 
        return attackType; }

    public String getAttackSignature() { 
        return attackSignature; }

    public String getActionTaken() { 
        return actionTaken; }

    public String getSeverityLevel() { 
        return severityLevel; }

    public String getUserInformation() { 
        return userInformation; }

    public String getDeviceInformation() {
         return deviceInformation; }

    public String getNetworkSegment() {
         return networkSegment; }

    public String getGeoLocationData() { 
        return geoLocationData; }

    public String getProxyInformation() { 
        return proxyInformation; }

    public String getFirewallLogs() { 
        return firewallLogs; }

    public String getIdsIpsAlerts() {
         return idsIpsAlerts; }

    public String getLogSource() { 
        return logSource; }
        
}
