import React from 'react'
import NavBar from './components/NavBar'
import { Routes, Route } from 'react-router-dom'
import RoomOverview from './pages/RoomOverview'
import DeviceList from './pages/DeviceList'
import EnergySummary from './pages/EnergySummary'
import ScheduleManager from './pages/ScheduleManager'

export default function App(){
  return (
    <div>
      <NavBar />
      <Routes>
        <Route path="/" element={<RoomOverview/>} />
        <Route path="/rooms" element={<RoomOverview/>} />
        <Route path="/devices" element={<DeviceList/>} />
        <Route path="/energy" element={<EnergySummary/>} />
        <Route path="/schedules" element={<ScheduleManager/>} />
      </Routes>
    </div>
  )
}
