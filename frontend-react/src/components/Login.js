import React, { useState } from 'react';
import {
  Paper,
  TextField,
  Button,
  Typography,
  Box,
  Alert
} from '@mui/material';

const Login = ({ onLogin }) => {
  const [credentials, setCredentials] = useState({
    email: '',
    password: ''
  });
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState('');

  const handleChange = (e) => {
    const { name, value } = e.target;
    setCredentials(prev => ({
      ...prev,
      [name]: value
    }));
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    setLoading(true);
    setError('');

    try {
      await onLogin(credentials);
    } catch (err) {
      setError('Email ou senha incorretos');
    } finally {
      setLoading(false);
    }
  };

  // Dados de demonstração
  const demoCredentials = {
    email: 'demo@daviddamasceno.com',
    password: 'demo123'
  };

  const fillDemoData = () => {
    setCredentials(demoCredentials);
  };

  return (
    <Paper elevation={3} sx={{ p: 4, maxWidth: 400, mx: 'auto' }}>
      <Typography variant="h4" align="center" gutterBottom>
        Demo Portfolio
      </Typography>
      
      <Typography variant="h6" align="center" color="textSecondary" gutterBottom>
        Sistema de Gerenciamento de Tasks
      </Typography>

      {error && (
        <Alert severity="error" sx={{ mb: 2 }}>
          {error}
        </Alert>
      )}

      <Alert severity="info" sx={{ mb: 3 }}>
        <Typography variant="body2">
          <strong>Demonstração</strong><br />
          Use as credenciais de demonstração para testar o sistema.
        </Typography>
        <Button 
          size="small" 
          onClick={fillDemoData}
          sx={{ mt: 1 }}
        >
          Preencher dados de demo
        </Button>
      </Alert>

      <form onSubmit={handleSubmit}>
        <TextField
          fullWidth
          label="Email"
          name="email"
          type="email"
          value={credentials.email}
          onChange={handleChange}
          margin="normal"
          required
          autoComplete="email"
        />
        
        <TextField
          fullWidth
          label="Senha"
          name="password"
          type="password"
          value={credentials.password}
          onChange={handleChange}
          margin="normal"
          required
          autoComplete="current-password"
        />

        <Button
          type="submit"
          fullWidth
          variant="contained"
          sx={{ mt: 3, mb: 2 }}
          disabled={loading}
        >
          {loading ? 'Entrando...' : 'Entrar'}
        </Button>
      </form>

      <Box mt={3}>
        <Typography variant="body2" color="textSecondary" align="center">
          Desenvolvido por <strong>David Damasceno</strong>
        </Typography>
        <Typography variant="body2" color="textSecondary" align="center">
          Demonstração de competências Full-Stack
        </Typography>
      </Box>
    </Paper>
  );
};

export default Login;
