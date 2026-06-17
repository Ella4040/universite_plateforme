const express = require('express');
const axios = require('axios');
const cors = require('cors');

const app = express();
const PORT = 3000;

app.use(cors());
app.use(express.json());

// Proxy direct pour admin - SANS AUCUNE VÉRIFICATION
app.all('/api/admin/*', async (req, res) => {
    const targetUrl = `http://localhost:8084${req.originalUrl}`;
    console.log(`🔄 ${req.method} ${req.originalUrl} -> ${targetUrl}`);
    
    try {
        const response = await axios({
            method: req.method,
            url: targetUrl,
            data: req.body,
            headers: { 'Content-Type': 'application/json' }
        });
        res.json(response.data);
    } catch (error) {
        console.error('Erreur:', error.message);
        res.status(error.response?.status || 500).json(error.response?.data || { error: error.message });
    }
});

// Proxy pour auth login
app.post('/api/auth/login', async (req, res) => {
    try {
        const response = await axios.post('http://localhost:8081/api/auth/login', req.body);
        res.json(response.data);
    } catch (error) {
        res.status(error.response?.status || 500).json(error.response?.data || { error: error.message });
    }
});

app.listen(PORT, () => {
    console.log(`\n🚀 Middleware minimal démarré sur le port ${PORT}`);
    console.log(`📡 Test: curl http://localhost:${PORT}/api/admin/stats\n`);
});
