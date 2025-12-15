import React, {useEffect, useState} from 'react'
import api from '../api'
import Container from '@mui/material/Container'
import Typography from '@mui/material/Typography'
import Card from '@mui/material/Card'
import CardContent from '@mui/material/CardContent'

export default function EnergySummary(){
  const [summary, setSummary] = useState<any>(null)
  useEffect(()=>{ let mounted=true; api.get('/api/energy/summary').then(r=>{ if(mounted) setSummary(r.data) }).catch(()=>{ if(mounted) setSummary(null) }); return ()=>{ mounted=false } },[])

  return (
    <Container sx={{mt:2}}>
      <Typography variant="h4" gutterBottom>Energy Usage Summary</Typography>
      {summary ? (
        <Card>
          <CardContent>
            <Typography>Total kWh: {summary.total_kwh}</Typography>
            <Typography>Records: {summary.count}</Typography>
          </CardContent>
        </Card>
      ) : <Typography>Loading...</Typography>}
    </Container>
  )
}
