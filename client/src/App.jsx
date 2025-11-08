import { useState } from 'react'

import LandingPage from './pages/LandingPage'
import { Routes, Route } from "react-router-dom";
import ActualPage from './pages/ActualPage'

const App = () => {
  const [text, setText] = useState("");

  return (
    <div>
      <Routes>
        <Route path="/" element={<LandingPage />} />
        <Route path="/actual" element={ <ActualPage /> } />
      </Routes>
    </div>
  )
}

export default App
