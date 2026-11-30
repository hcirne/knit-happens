import { Route, Routes } from 'react-router'
import Layout from './components/Layout'
import ExplorePage from './pages/ExplorePage'
import LoginPage from './pages/LoginPage'
import NotFoundPage from './pages/NotFoundPage'
import ProjectPage from './pages/ProjectPage'
import RegisterPage from './pages/RegisterPage'
import ShareProjectPage from './pages/ShareProjectPage'

// All pages are shown inside the shared Layout. More routes are added with each use case.
export default function App() {
  return (
    <Routes>
      <Route element={<Layout />}>
        <Route path="/" element={<ExplorePage />} />
        <Route path="/projects/new" element={<ShareProjectPage />} />
        <Route path="/projects/:id" element={<ProjectPage />} />
        <Route path="/register" element={<RegisterPage />} />
        <Route path="/login" element={<LoginPage />} />
        <Route path="*" element={<NotFoundPage />} />
      </Route>
    </Routes>
  )
}
