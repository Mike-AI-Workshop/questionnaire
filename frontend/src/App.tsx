import { Routes, Route, Link } from 'react-router-dom'
import RegisterPage from './pages/RegisterPage.tsx'

function HomePage() {
  return (
    <div className="page">
      <div className="card">
        <h1>智能问卷与反馈分析平台</h1>
        <p>当前我们先完成第二章的第一步：用户注册。</p>
        <Link className="primary-link" to="/register">
          去注册
        </Link>
      </div>
    </div>
  )
}

function App() {
  return (
    <Routes>
      <Route path="/" element={<HomePage />} />
      <Route path="/register" element={<RegisterPage />} />
    </Routes>
  )
}

export default App