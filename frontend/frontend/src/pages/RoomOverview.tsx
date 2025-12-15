import React, {useEffect, useState} from 'react'
import api from '../api'
import Container from '@mui/material/Container'
import Typography from '@mui/material/Typography'
import Grid from '@mui/material/Grid'
import Card from '@mui/material/Card'
import CardContent from '@mui/material/CardContent'

type Room = { id:number, name:string, location?:string }

export default function RoomOverview(){
  const [rooms, setRooms] = useState<Room[]>([])

  useEffect(()=>{
    let mounted = true
    api.get('/api/rooms').then(r=>{ if(mounted) setRooms(r.data) }).catch(()=>{ if(mounted) setRooms([]) })
    return ()=>{ mounted = false }
  },[])

  return (
    <Container sx={{mt:2}}>
      <Typography variant="h4" gutterBottom>Room Overview</Typography>
      <Grid container spacing={2}>
        {rooms.map(room=> (
          <Grid item key={room.id} xs={12} sm={6} md={4}>
            <Card>
              <CardContent>
                <Typography variant="h6">{room.name}</Typography>
                <Typography color="text.secondary">{room.location}</Typography>
              </CardContent>
            </Card>
          </Grid>
        ))}
      </Grid>
    </Container>
  )
}
