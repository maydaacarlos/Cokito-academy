const express = require('express');
const cors = require('cors');
const app = express();
const port = 3000;

// Enable CORS
app.use(cors());

// Route for the root ("/")
app.get('/', (req, res) => {
    res.send('Node.js Backend funcionando junto con Spring Boot sin Maven!');
});

// Route for users (Integration with Spring Boot backend)
app.get('/api/users', (req, res) => {
    res.json([{ id: 1, name: 'John Doe', email: 'johndoe@example.com' }]);
});

app.listen(port, () => {
    console.log(`Server is running on http://localhost:${port}`);
});
