export default function QueueWaitingPage() {
  return (
    <div className="min-h-screen flex items-center justify-center">
      <div className="text-center">
        <h1 className="text-2xl font-bold mb-4">대기 중...</h1>
        <p className="text-gray-600">앞에 N명이 대기 중입니다</p>
        {/* TODO: Sprint 2 — 폴링 기반 대기열 상태 표시 */}
      </div>
    </div>
  )
}
