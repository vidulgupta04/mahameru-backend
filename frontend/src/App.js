import React from 'react';
import { BrowserRouter as Router, Route, Switch } from 'react-router-dom';
import testpage from './pages/testpage';
import './App.css';

function App() {
  return (
    <Router>
      <Switch>
        <Route exact path="/" component={testpage} />
      </Switch>
    </Router>
  );
}

export default App;
