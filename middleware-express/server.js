const express = require('express');
const cors = require('cors');
const axios = require('axios');
const helmet = require('helmet');

const app = express();
const PORT = 3000;

app.use(helmet({ crossOriginResourcePolicy: { policy: "cross-origin" } }));
app.use(cors());
app.use(express.json());

const SERVICES = {
    auth: 'http://localhost:8081',
    etudiant: 'http://localhost:8082',
    formation: 'http://localhost:8083',
    admin: 'http://localhost:8084',
    insertion: 'http://localhost:8085',
    communication: 'http://localhost:8086'
};

const proxyRequest = async (req, res, serviceUrl, serviceName) => {
    try {
        const url = `${serviceUrl}${req.originalUrl}`;
        console.log(`🔄 ${req.method} ${req.originalUrl} -> ${serviceName}`);
        const response = await axios({
            method: req.method,
            url: url,
            data: req.body,
            headers: { 'Content-Type': 'application/json' }
        });
        res.json(response.data);
    } catch (error) {
        console.error(`❌ Erreur ${serviceName}:`, error.message);
        res.status(error.response?.status || 500).json(error.response?.data || { error: error.message });
    }
};

// Routes
app.post('/api/auth/login', (req, res) => proxyRequest(req, res, SERVICES.auth, 'auth'));
app.post('/api/auth/register', (req, res) => proxyRequest(req, res, SERVICES.auth, 'auth'));
app.get('/api/auth/generate-token', (req, res) => proxyRequest(req, res, SERVICES.auth, 'auth'));

app.use('/api/etudiants', (req, res) => proxyRequest(req, res, SERVICES.etudiant, 'etudiant'));
app.use('/api/formations', (req, res) => proxyRequest(req, res, SERVICES.formation, 'formation'));
app.use('/api/admin', (req, res) => proxyRequest(req, res, SERVICES.admin, 'admin'));
app.use('/api/insertion', (req, res) => proxyRequest(req, res, SERVICES.insertion, 'insertion'));
app.use('/api/communication', (req, res) => proxyRequest(req, res, SERVICES.communication, 'communication'));

app.get('/health', (req, res) => res.json({ status: 'OK', services: SERVICES }));

app.listen(PORT, () => {
    console.log(`\n🚀 Middleware démarré sur le port ${PORT}`);
    console.log(`🔗 Auth service: ${SERVICES.auth}\n`);
});
