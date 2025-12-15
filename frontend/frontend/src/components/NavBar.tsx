import React from 'react'
import AppBar from '@mui/material/AppBar'
import Toolbar from '@mui/material/Toolbar'
import Typography from '@mui/material/Typography'
import Button from '@mui/material/Button'
import { Link } from 'react-router-dom'

export default function NavBar(){
  return (
    <AppBar position="static">
      <Toolbar>
        <Typography variant="h6" sx={{flexGrow:1}}>Smart Home Energy</Typography>
        <Button color="inherit" component={Link} to="/rooms">Rooms</Button>
        <Button color="inherit" component={Link} to="/devices">Devices</Button>
        <Button color="inherit" component={Link} to="/energy">Energy</Button>
        <Button color="inherit" component={Link} to="/schedules">Schedules</Button>
      </Toolbar>
    </AppBar>
  )
}
