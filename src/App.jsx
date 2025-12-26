import React from 'react'
import { Route, Routes } from 'react-router-dom'
import Home from './Components/Home'
import Playlist from './Components/Playlist'
import Register from './Components/Register'
import Login from './Components/Login'


const App = () => {
  return (
    <div>
      <Routes>
        <Route path='/' element={<Login/>}/>
        <Route path='/home' element={<Home/>}/>
        <Route path='/playlist' element={<Playlist/>}/>
        <Route path='/register' element={<Register/>}/>
        {/* <Route path='/login' element={<Login/>}/> */}
      </Routes>
    </div>
  )
}

export default App