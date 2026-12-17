const http = require('http');
const PORT = process.env.PORT || 4500;

const users = [
  { id: 1, username: 'user', email: 'user@example.com', role: 'USER' },
  { id: 2, username: 'admin', email: 'admin@example.com', role: 'ADMIN' },
  { id: 3, username: 'jdoe', email: 'jdoe@example.com', role: 'USER' }
];

const customers = [
  { id: 1, name: 'Acme Corp', email: 'contact@acme.example.com', active: true },
  { id: 2, name: 'Globex Inc', email: 'info@globex.example.com', active: true },
  { id: 3, name: 'Initech', email: 'hello@initech.example.com', active: false }
];

function json(res, status, body) {
  res.writeHead(status, { 'Content-Type': 'application/json' });
  res.end(JSON.stringify(body));
}

function text(res, status, body) {
  res.writeHead(status, { 'Content-Type': 'text/plain; charset=utf-8' });
  res.end(body);
}

const server = http.createServer((req, res) => {
  const method = req.method;
  const parsed = new URL(req.url, 'http://localhost');
  const path = parsed.pathname.replace(/\/+$/, '') || '/';

  // @endpoint GET /api/v1/hello
  if (method === 'GET' && path === '/api/v1/hello') {
    const name = parsed.searchParams.get('name');
    return text(res, 200, name ? 'Hello, ' + name + '!' : 'Hello, World!');
  }

  // @endpoint GET /api/users
  if (method === 'GET' && path === '/api/users') {
    return json(res, 200, users);
  }

  // @endpoint GET /api/users/user
  if (method === 'GET' && path === '/api/users/user') {
    return json(res, 200, users[0]);
  }

  // @endpoint GET /api/customers
  if (method === 'GET' && path === '/api/customers') {
    return json(res, 200, customers);
  }

    // @endpoint GET /api/customers/customer
  if (method === 'GET' && path === '/api/customers/customer') {
    return json(res, 200, customer[0]);
  }

  json(res, 404, { error: 'Mock route not defined', method, url: req.url });
});

server.listen(PORT);
