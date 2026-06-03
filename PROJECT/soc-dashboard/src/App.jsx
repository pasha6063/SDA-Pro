import React, { useState, useEffect } from 'react';

// Mock data for when services are not running
const MOCK_ALERTS = [
  { id: 1, description: 'SQL Injection Attempt', severity: 'CRITICAL' },
  { id: 2, description: 'Port Scan Detected', severity: 'HIGH' },
  { id: 3, description: 'Unusual Login Pattern', severity: 'MEDIUM' },
];

const MOCK_INCIDENTS = [
  { id: 1, title: 'Data Breach Investigation', status: 'IN_PROGRESS' },
  { id: 2, title: 'Malware Detection Response', status: 'RESOLVED' },
];

const getSeverityColor = (severity) => {
  const colors = {
    CRITICAL: { bg: '#fff5f5', border: '#ff1744', text: '#c41c3b' },
    HIGH: { bg: '#fff8f0', border: '#ff9100', text: '#e65100' },
    MEDIUM: { bg: '#fffde7', border: '#fbc02d', text: '#f57f17' },
    LOW: { bg: '#f1f8e9', border: '#558b2f', text: '#33691e' }
  };
  return colors[severity] || colors.LOW;
};

const getStatusColor = (status) => {
  const colors = {
    RESOLVED: { bg: '#e8f5e9', border: '#388e3c', text: '#1b5e20' },
    IN_PROGRESS: { bg: '#e3f2fd', border: '#1976d2', text: '#0d47a1' },
    PENDING: { bg: '#fff3e0', border: '#f57c00', text: '#e65100' }
  };
  return colors[status] || colors.PENDING;
};

export function App() {
  const [alerts, setAlerts] = useState([]);
  const [incidents, setIncidents] = useState([]);
  const [loading, setLoading] = useState(false);
  const [servicesAvailable, setServicesAvailable] = useState(false);
  const [useMockData, setUseMockData] = useState(true);
  
  useEffect(() => {
    fetchData();
  }, []);
  
  const fetchData = async () => {
    setLoading(true);
    try {
      const alertRes = await fetch('http://localhost:8081/api/alerts', { timeout: 5000 });
      const incidentRes = await fetch('http://localhost:8083/api/incidents', { timeout: 5000 });
      
      if (alertRes.ok && incidentRes.ok) {
        setAlerts(await alertRes.json());
        setIncidents(await incidentRes.json());
        setServicesAvailable(true);
        setUseMockData(false);
      } else {
        throw new Error('Services returned error responses');
      }
    } catch (error) {
      console.warn('Services not available, using mock data:', error.message);
      setAlerts(MOCK_ALERTS);
      setIncidents(MOCK_INCIDENTS);
      setServicesAvailable(false);
      setUseMockData(true);
    } finally {
      setLoading(false);
    }
  };
  
  const criticalAlerts = alerts.filter(a => a.severity === 'CRITICAL').length;
  const highAlerts = alerts.filter(a => a.severity === 'HIGH').length;
  const resolvedIncidents = incidents.filter(i => i.status === 'RESOLVED').length;
  
  return (
    <div style={{ 
      fontFamily: "'Segoe UI', 'Roboto', sans-serif",
      backgroundColor: '#0f1419',
      minHeight: '100vh',
      color: '#e1e8ed',
      display: 'flex',
      flexDirection: 'column'
    }}>
      {/* Header */}
      <div style={{
        background: 'linear-gradient(135deg, #1e3c72 0%, #2a5298 100%)',
        padding: '30px 40px',
        boxShadow: '0 4px 20px rgba(0,0,0,0.3)',
        borderBottom: '3px solid #00d4ff'
      }}>
        <div style={{ maxWidth: '1400px', margin: '0 auto' }}>
          <h1 style={{ 
            fontSize: '42px', 
            fontWeight: '700', 
            margin: '0 0 10px 0',
            letterSpacing: '-0.5px'
          }}>
            🛡️ SDA-Pro SOC Dashboard
          </h1>
          <p style={{ 
            fontSize: '14px', 
            color: '#b0bec5', 
            margin: '0',
            letterSpacing: '0.5px'
          }}>
            Real-time Security Incident Response & Threat Management Platform
          </p>
        </div>
      </div>

      {/* Status Banner */}
      <div style={{ 
        padding: '16px 40px',
        backgroundColor: useMockData ? '#4a3520' : '#1b5e20',
        borderLeft: '4px solid ' + (useMockData ? '#ff9100' : '#4caf50'),
        display: 'flex',
        alignItems: 'center',
        gap: '12px'
      }}>
        <span style={{ fontSize: '20px' }}>
          {servicesAvailable ? '🟢' : '🟡'}
        </span>
        <span style={{ fontSize: '14px', fontWeight: '500' }}>
          {servicesAvailable ? '✅ All Services Connected' : '⚠️ Using Mock Data (Services Offline)'}
        </span>
      </div>

      {/* Main Content */}
      <div style={{ 
        flex: 1,
        padding: '40px',
        maxWidth: '1400px',
        margin: '0 auto',
        width: '100%'
      }}>
        
        {/* Stats Grid */}
        <div style={{
          display: 'grid',
          gridTemplateColumns: 'repeat(auto-fit, minmax(200px, 1fr))',
          gap: '20px',
          marginBottom: '40px'
        }}>
          <StatCard label="Total Alerts" value={alerts.length} icon="🔔" color="#00d4ff" />
          <StatCard label="Critical" value={criticalAlerts} icon="🔴" color="#ff1744" />
          <StatCard label="High Priority" value={highAlerts} icon="🟠" color="#ff9100" />
          <StatCard label="Incidents Resolved" value={resolvedIncidents} icon="✅" color="#4caf50" />
        </div>

        {/* Two Column Layout */}
        <div style={{
          display: 'grid',
          gridTemplateColumns: 'repeat(auto-fit, minmax(600px, 1fr))',
          gap: '30px'
        }}>
          
          {/* Alerts Section */}
          <div style={{
            backgroundColor: '#1a1f29',
            borderRadius: '12px',
            overflow: 'hidden',
            boxShadow: '0 8px 32px rgba(0, 0, 0, 0.3)',
            border: '1px solid #2a3f5f'
          }}>
            <div style={{
              padding: '24px',
              backgroundColor: '#232d3c',
              borderBottom: '1px solid #3a4f6f',
              display: 'flex',
              alignItems: 'center',
              gap: '12px'
            }}>
              <span style={{ fontSize: '24px' }}>🔔</span>
              <h2 style={{ 
                fontSize: '20px', 
                fontWeight: '600', 
                margin: 0,
                color: '#00d4ff'
              }}>
                Alerts
              </h2>
              <span style={{
                marginLeft: 'auto',
                backgroundColor: '#00d4ff',
                color: '#0f1419',
                padding: '6px 12px',
                borderRadius: '20px',
                fontSize: '12px',
                fontWeight: '700'
              }}>
                {alerts.length}
              </span>
            </div>
            
            <div style={{ padding: '24px' }}>
              {loading ? (
                <div style={{ textAlign: 'center', padding: '40px 0' }}>
                  <p style={{ color: '#7a8a9a' }}>Loading...</p>
                </div>
              ) : alerts.length === 0 ? (
                <p style={{ color: '#7a8a9a', textAlign: 'center', padding: '40px 0' }}>No alerts</p>
              ) : (
                <div style={{ display: 'flex', flexDirection: 'column', gap: '12px' }}>
                  {alerts.map(alert => {
                    const colors = getSeverityColor(alert.severity);
                    return (
                      <div key={alert.id} style={{
                        padding: '16px',
                        backgroundColor: colors.bg,
                        border: `2px solid ${colors.border}`,
                        borderRadius: '8px',
                        transition: 'all 0.3s ease',
                        cursor: 'pointer'
                      }}
                      onMouseOver={(e) => e.currentTarget.style.boxShadow = '0 4px 12px rgba(0,212,255,0.2)'}
                      onMouseOut={(e) => e.currentTarget.style.boxShadow = 'none'}
                      >
                        <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'start' }}>
                          <div style={{ flex: 1 }}>
                            <p style={{ 
                              fontSize: '14px', 
                              fontWeight: '600', 
                              margin: '0 0 6px 0',
                              color: '#1a1f29'
                            }}>
                              {alert.description}
                            </p>
                          </div>
                          <span style={{
                            display: 'inline-block',
                            padding: '4px 10px',
                            backgroundColor: colors.border,
                            color: 'white',
                            borderRadius: '4px',
                            fontSize: '11px',
                            fontWeight: '700',
                            marginLeft: '12px'
                          }}>
                            {alert.severity}
                          </span>
                        </div>
                      </div>
                    );
                  })}
                </div>
              )}
            </div>
          </div>

          {/* Incidents Section */}
          <div style={{
            backgroundColor: '#1a1f29',
            borderRadius: '12px',
            overflow: 'hidden',
            boxShadow: '0 8px 32px rgba(0, 0, 0, 0.3)',
            border: '1px solid #2a3f5f'
          }}>
            <div style={{
              padding: '24px',
              backgroundColor: '#232d3c',
              borderBottom: '1px solid #3a4f6f',
              display: 'flex',
              alignItems: 'center',
              gap: '12px'
            }}>
              <span style={{ fontSize: '24px' }}>⚡</span>
              <h2 style={{ 
                fontSize: '20px', 
                fontWeight: '600', 
                margin: 0,
                color: '#00d4ff'
              }}>
                Incidents
              </h2>
              <span style={{
                marginLeft: 'auto',
                backgroundColor: '#00d4ff',
                color: '#0f1419',
                padding: '6px 12px',
                borderRadius: '20px',
                fontSize: '12px',
                fontWeight: '700'
              }}>
                {incidents.length}
              </span>
            </div>
            
            <div style={{ padding: '24px' }}>
              {loading ? (
                <div style={{ textAlign: 'center', padding: '40px 0' }}>
                  <p style={{ color: '#7a8a9a' }}>Loading...</p>
                </div>
              ) : incidents.length === 0 ? (
                <p style={{ color: '#7a8a9a', textAlign: 'center', padding: '40px 0' }}>No incidents</p>
              ) : (
                <div style={{ display: 'flex', flexDirection: 'column', gap: '12px' }}>
                  {incidents.map(incident => {
                    const colors = getStatusColor(incident.status);
                    return (
                      <div key={incident.id} style={{
                        padding: '16px',
                        backgroundColor: colors.bg,
                        border: `2px solid ${colors.border}`,
                        borderRadius: '8px',
                        transition: 'all 0.3s ease',
                        cursor: 'pointer'
                      }}
                      onMouseOver={(e) => e.currentTarget.style.boxShadow = '0 4px 12px rgba(0,212,255,0.2)'}
                      onMouseOut={(e) => e.currentTarget.style.boxShadow = 'none'}
                      >
                        <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'start' }}>
                          <div style={{ flex: 1 }}>
                            <p style={{ 
                              fontSize: '14px', 
                              fontWeight: '600', 
                              margin: '0 0 6px 0',
                              color: colors.text
                            }}>
                              {incident.title}
                            </p>
                          </div>
                          <span style={{
                            display: 'inline-block',
                            padding: '4px 10px',
                            backgroundColor: colors.border,
                            color: 'white',
                            borderRadius: '4px',
                            fontSize: '11px',
                            fontWeight: '700',
                            marginLeft: '12px'
                          }}>
                            {incident.status}
                          </span>
                        </div>
                      </div>
                    );
                  })}
                </div>
              )}
            </div>
          </div>
        </div>

        {/* Action Buttons */}
        <div style={{
          marginTop: '40px',
          display: 'flex',
          gap: '12px',
          justifyContent: 'center'
        }}>
          <button 
            onClick={fetchData}
            style={{
              padding: '12px 28px',
              backgroundColor: '#00d4ff',
              color: '#0f1419',
              border: 'none',
              borderRadius: '8px',
              cursor: 'pointer',
              fontSize: '14px',
              fontWeight: '600',
              transition: 'all 0.3s ease',
              boxShadow: '0 4px 15px rgba(0, 212, 255, 0.3)',
              letterSpacing: '0.5px'
            }}
            onMouseOver={(e) => {
              e.target.style.backgroundColor = '#00b8cc';
              e.target.style.boxShadow = '0 6px 20px rgba(0, 212, 255, 0.5)';
              e.target.style.transform = 'translateY(-2px)';
            }}
            onMouseOut={(e) => {
              e.target.style.backgroundColor = '#00d4ff';
              e.target.style.boxShadow = '0 4px 15px rgba(0, 212, 255, 0.3)';
              e.target.style.transform = 'translateY(0)';
            }}
          >
            🔄 Refresh Data
          </button>
        </div>
      </div>

      {/* Footer */}
      <div style={{
        backgroundColor: '#0a0d12',
        borderTop: '1px solid #2a3f5f',
        padding: '24px 40px',
        textAlign: 'center',
        color: '#7a8a9a',
        fontSize: '12px'
      }}>
        <p style={{ margin: 0 }}>
          © 2026 SDA-Pro Security Operations Center • Real-time Threat Detection & Response
        </p>
      </div>
    </div>
  );
}

function StatCard({ label, value, icon, color }) {
  return (
    <div style={{
      backgroundColor: '#1a1f29',
      borderRadius: '12px',
      padding: '20px',
      border: `1px solid ${color}40`,
      transition: 'all 0.3s ease',
      cursor: 'pointer'
    }}
    onMouseOver={(e) => {
      e.currentTarget.style.backgroundColor = '#232d3c';
      e.currentTarget.style.boxShadow = `0 8px 20px ${color}20`;
      e.currentTarget.style.borderColor = color;
    }}
    onMouseOut={(e) => {
      e.currentTarget.style.backgroundColor = '#1a1f29';
      e.currentTarget.style.boxShadow = 'none';
      e.currentTarget.style.borderColor = `${color}40`;
    }}
    >
      <div style={{ fontSize: '32px', marginBottom: '12px' }}>{icon}</div>
      <div style={{ 
        fontSize: '28px', 
        fontWeight: '700',
        color: color,
        marginBottom: '6px'
      }}>
        {value}
      </div>
      <div style={{ 
        fontSize: '12px', 
        color: '#7a8a9a',
        letterSpacing: '0.5px'
      }}>
        {label}
      </div>
    </div>
  );
}

export default App;
