import React, {useEffect, useState} from 'react'
import api from '../api'
import Container from '@mui/material/Container'
import Typography from '@mui/material/Typography'
import Table from '@mui/material/Table'
import TableBody from '@mui/material/TableBody'
import TableCell from '@mui/material/TableCell'
import TableHead from '@mui/material/TableHead'
import TableRow from '@mui/material/TableRow'

export default function DeviceList(){
  const [devices, setDevices] = useState<any[]>([])
  useEffect(()=>{ let mounted=true; api.get('/api/devices').then(r=>{ if(mounted) setDevices(r.data) }).catch(()=>{ if(mounted) setDevices([]) }); return ()=>{ mounted=false } },[])

  return (
    <Container sx={{mt:2}}>
      <Typography variant="h4" gutterBottom>Device List</Typography>
      <Table>
        <TableHead>
          <TableRow>
            <TableCell>Name</TableCell>
            <TableCell>Type</TableCell>
            <TableCell>Room</TableCell>
          </TableRow>
        </TableHead>
        <TableBody>
          {devices.map(d=> (
            <TableRow key={d.id}>
              <TableCell>{d.name}</TableCell>
              <TableCell>{d.type}</TableCell>
              <TableCell>{d.room?.name}</TableCell>
            </TableRow>
          ))}
        </TableBody>
      </Table>
    </Container>
  )
}
