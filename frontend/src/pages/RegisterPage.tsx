import { useState } from 'react'
import { Link } from 'react-router-dom'

type RegisterForm = {
  username: string
  email: string
  password: string
}

type RegisterResponse = {
  id: number
  username: string
  email: string
}

type ErrorResponse = {
  message?: string
}

function RegisterPage() {
  const [formData, setFormData] = useState<RegisterForm>({
    username: '',
    email: '',
    password: '',
  })

  const [loading, setLoading] = useState(false)
  const [successMessage, setSuccessMessage] = useState('')
  const [errorMessage, setErrorMessage] = useState('')

  const handleChange = (
    event: React.ChangeEvent<HTMLInputElement>,
  ) => {
    const { name, value } = event.target
    setFormData((prev) => ({
      ...prev,
      [name]: value,
    }))
  }

  const handleSubmit = async (event: React.SyntheticEvent<HTMLFormElement>) => {


    event.preventDefault()
    setLoading(true)
    setSuccessMessage('')
    setErrorMessage('')

    try {
      const response = await fetch('/api/auth/register', {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json',
        },
        body: JSON.stringify(formData),
      })

      const data: RegisterResponse | ErrorResponse = await response.json()

      if (!response.ok) {
        throw new Error((data as ErrorResponse).message || '注册失败')
      }

      setSuccessMessage(`注册成功，欢迎你，${(data as RegisterResponse).username}`)
      setFormData({
        username: '',
        email: '',
        password: '',
      })
    } catch (error) {
      const message =
        error instanceof Error ? error.message : '发生未知错误'
      setErrorMessage(message)
    } finally {
      setLoading(false)
    }
  }

  return (
    <div className="page">
      <div className="card">
        <h1>用户注册</h1>
        <p className="description">填写信息后，将调用后端接口完成注册。</p>

        <form className="form" onSubmit={handleSubmit}>
          <label>
            用户名
            <input
              type="text"
              name="username"
              value={formData.username}
              onChange={handleChange}
              placeholder="请输入用户名"
            />
          </label>

          <label>
            邮箱
            <input
              type="email"
              name="email"
              value={formData.email}
              onChange={handleChange}
              placeholder="请输入邮箱"
            />
          </label>

          <label>
            密码
            <input
              type="password"
              name="password"
              value={formData.password}
              onChange={handleChange}
              placeholder="请输入密码"
            />
          </label>

          <button type="submit" disabled={loading}>
            {loading ? '注册中...' : '立即注册'}
          </button>
        </form>

        {successMessage && <p className="success-message">{successMessage}</p>}
        {errorMessage && <p className="error-message">{errorMessage}</p>}

        <div className="footer-link">
          <Link to="/">返回首页</Link>
        </div>
      </div>
    </div>
  )
}

export default RegisterPage
